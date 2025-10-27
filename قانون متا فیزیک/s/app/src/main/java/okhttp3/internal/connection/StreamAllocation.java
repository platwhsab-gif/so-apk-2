package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Internal;
import okhttp3.internal.http.HttpCodec;
import okhttp3.internal.http1.Http1Codec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Codec;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes.dex */
public final class StreamAllocation {
    static final /* synthetic */ boolean $assertionsDisabled;
    public final Address address;
    private final Object callStackTrace;
    private boolean canceled;
    private HttpCodec codec;
    private RealConnection connection;
    private final ConnectionPool connectionPool;
    private int refusedStreamCount;
    private boolean released;
    private Route route;
    private final RouteSelector routeSelector;

    static {
        $assertionsDisabled = !StreamAllocation.class.desiredAssertionStatus();
    }

    public StreamAllocation(ConnectionPool connectionPool, Address address, Object callStackTrace) {
        this.connectionPool = connectionPool;
        this.address = address;
        this.routeSelector = new RouteSelector(address, routeDatabase());
        this.callStackTrace = callStackTrace;
    }

    public HttpCodec newStream(OkHttpClient client, boolean doExtensiveHealthChecks) throws IllegalArgumentException {
        HttpCodec resultCodec;
        int connectTimeout = client.connectTimeoutMillis();
        int readTimeout = client.readTimeoutMillis();
        int writeTimeout = client.writeTimeoutMillis();
        boolean connectionRetryEnabled = client.retryOnConnectionFailure();
        try {
            RealConnection resultConnection = findHealthyConnection(connectTimeout, readTimeout, writeTimeout, connectionRetryEnabled, doExtensiveHealthChecks);
            if (resultConnection.http2Connection != null) {
                resultCodec = new Http2Codec(client, this, resultConnection.http2Connection);
            } else {
                resultConnection.socket().setSoTimeout(readTimeout);
                resultConnection.source.timeout().timeout(readTimeout, TimeUnit.MILLISECONDS);
                resultConnection.sink.timeout().timeout(writeTimeout, TimeUnit.MILLISECONDS);
                resultCodec = new Http1Codec(client, this, resultConnection.source, resultConnection.sink);
            }
            synchronized (this.connectionPool) {
                this.codec = resultCodec;
            }
            return resultCodec;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    private RealConnection findHealthyConnection(int connectTimeout, int readTimeout, int writeTimeout, boolean connectionRetryEnabled, boolean doExtensiveHealthChecks) throws IOException, IllegalArgumentException {
        RealConnection candidate;
        while (true) {
            candidate = findConnection(connectTimeout, readTimeout, writeTimeout, connectionRetryEnabled);
            synchronized (this.connectionPool) {
                if (candidate.successCount != 0) {
                    if (candidate.isHealthy(doExtensiveHealthChecks)) {
                        break;
                    }
                    noNewStreams();
                } else {
                    break;
                }
            }
        }
        return candidate;
    }

    private RealConnection findConnection(int connectTimeout, int readTimeout, int writeTimeout, boolean connectionRetryEnabled) throws IOException, IllegalArgumentException {
        synchronized (this.connectionPool) {
            if (this.released) {
                throw new IllegalStateException("released");
            }
            if (this.codec != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.canceled) {
                throw new IOException("Canceled");
            }
            RealConnection allocatedConnection = this.connection;
            if (allocatedConnection == null || allocatedConnection.noNewStreams) {
                RealConnection pooledConnection = Internal.instance.get(this.connectionPool, this.address, this);
                if (pooledConnection != null) {
                    this.connection = pooledConnection;
                    return pooledConnection;
                }
                Route selectedRoute = this.route;
                if (selectedRoute == null) {
                    selectedRoute = this.routeSelector.next();
                    synchronized (this.connectionPool) {
                        this.route = selectedRoute;
                        this.refusedStreamCount = 0;
                    }
                }
                RealConnection newConnection = new RealConnection(selectedRoute);
                synchronized (this.connectionPool) {
                    acquire(newConnection);
                    Internal.instance.put(this.connectionPool, newConnection);
                    this.connection = newConnection;
                    if (this.canceled) {
                        throw new IOException("Canceled");
                    }
                }
                newConnection.connect(connectTimeout, readTimeout, writeTimeout, this.address.connectionSpecs(), connectionRetryEnabled);
                routeDatabase().connected(newConnection.route());
                return newConnection;
            }
            return allocatedConnection;
        }
    }

    public void streamFinished(boolean noNewStreams, HttpCodec codec) {
        synchronized (this.connectionPool) {
            if (codec != null) {
                if (codec == this.codec) {
                    if (!noNewStreams) {
                        this.connection.successCount++;
                    }
                }
            }
            throw new IllegalStateException("expected " + this.codec + " but was " + codec);
        }
        deallocate(noNewStreams, false, true);
    }

    public HttpCodec codec() {
        HttpCodec httpCodec;
        synchronized (this.connectionPool) {
            httpCodec = this.codec;
        }
        return httpCodec;
    }

    private RouteDatabase routeDatabase() {
        return Internal.instance.routeDatabase(this.connectionPool);
    }

    public synchronized RealConnection connection() {
        return this.connection;
    }

    public void release() {
        deallocate(false, true, false);
    }

    public void noNewStreams() {
        deallocate(true, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000b A[Catch: all -> 0x005a, TryCatch #0 {, blocks: (B:6:0x0007, B:8:0x000b, B:9:0x000e, B:12:0x0014, B:13:0x0019, B:15:0x001d, B:17:0x0021, B:19:0x0027, B:21:0x0036, B:23:0x004a, B:24:0x004c, B:25:0x004f), top: B:32:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void deallocate(boolean r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            r0 = 0
            okhttp3.ConnectionPool r2 = r5.connectionPool
            monitor-enter(r2)
            if (r8 == 0) goto L9
            r1 = 0
            r5.codec = r1     // Catch: java.lang.Throwable -> L5a
        L9:
            if (r7 == 0) goto Le
            r1 = 1
            r5.released = r1     // Catch: java.lang.Throwable -> L5a
        Le:
            okhttp3.internal.connection.RealConnection r1 = r5.connection     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L4f
            if (r6 == 0) goto L19
            okhttp3.internal.connection.RealConnection r1 = r5.connection     // Catch: java.lang.Throwable -> L5a
            r3 = 1
            r1.noNewStreams = r3     // Catch: java.lang.Throwable -> L5a
        L19:
            okhttp3.internal.http.HttpCodec r1 = r5.codec     // Catch: java.lang.Throwable -> L5a
            if (r1 != 0) goto L4f
            boolean r1 = r5.released     // Catch: java.lang.Throwable -> L5a
            if (r1 != 0) goto L27
            okhttp3.internal.connection.RealConnection r1 = r5.connection     // Catch: java.lang.Throwable -> L5a
            boolean r1 = r1.noNewStreams     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L4f
        L27:
            okhttp3.internal.connection.RealConnection r1 = r5.connection     // Catch: java.lang.Throwable -> L5a
            r5.release(r1)     // Catch: java.lang.Throwable -> L5a
            okhttp3.internal.connection.RealConnection r1 = r5.connection     // Catch: java.lang.Throwable -> L5a
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r1 = r1.allocations     // Catch: java.lang.Throwable -> L5a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L4c
            okhttp3.internal.connection.RealConnection r1 = r5.connection     // Catch: java.lang.Throwable -> L5a
            long r3 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L5a
            r1.idleAtNanos = r3     // Catch: java.lang.Throwable -> L5a
            okhttp3.internal.Internal r1 = okhttp3.internal.Internal.instance     // Catch: java.lang.Throwable -> L5a
            okhttp3.ConnectionPool r3 = r5.connectionPool     // Catch: java.lang.Throwable -> L5a
            okhttp3.internal.connection.RealConnection r4 = r5.connection     // Catch: java.lang.Throwable -> L5a
            boolean r1 = r1.connectionBecameIdle(r3, r4)     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L4c
            okhttp3.internal.connection.RealConnection r0 = r5.connection     // Catch: java.lang.Throwable -> L5a
        L4c:
            r1 = 0
            r5.connection = r1     // Catch: java.lang.Throwable -> L5a
        L4f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L59
            java.net.Socket r1 = r0.socket()
            okhttp3.internal.Util.closeQuietly(r1)
        L59:
            return
        L5a:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5a
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.deallocate(boolean, boolean, boolean):void");
    }

    public void cancel() {
        HttpCodec codecToCancel;
        RealConnection connectionToCancel;
        synchronized (this.connectionPool) {
            this.canceled = true;
            codecToCancel = this.codec;
            connectionToCancel = this.connection;
        }
        if (codecToCancel != null) {
            codecToCancel.cancel();
        } else if (connectionToCancel != null) {
            connectionToCancel.cancel();
        }
    }

    public void streamFailed(IOException e) {
        boolean noNewStreams = false;
        synchronized (this.connectionPool) {
            if (e instanceof StreamResetException) {
                StreamResetException streamResetException = (StreamResetException) e;
                if (streamResetException.errorCode == ErrorCode.REFUSED_STREAM) {
                    this.refusedStreamCount++;
                }
                if (streamResetException.errorCode != ErrorCode.REFUSED_STREAM || this.refusedStreamCount > 1) {
                    noNewStreams = true;
                    this.route = null;
                }
            } else if ((this.connection != null && !this.connection.isMultiplexed()) || (e instanceof ConnectionShutdownException)) {
                noNewStreams = true;
                if (this.connection.successCount == 0) {
                    if (this.route != null && e != null) {
                        this.routeSelector.connectFailed(this.route, e);
                    }
                    this.route = null;
                }
            }
        }
        deallocate(noNewStreams, false, true);
    }

    public void acquire(RealConnection connection) {
        if (!$assertionsDisabled && !Thread.holdsLock(this.connectionPool)) {
            throw new AssertionError();
        }
        connection.allocations.add(new StreamAllocationReference(this, this.callStackTrace));
    }

    private void release(RealConnection connection) {
        int size = connection.allocations.size();
        for (int i = 0; i < size; i++) {
            Reference<StreamAllocation> reference = connection.allocations.get(i);
            if (reference.get() == this) {
                connection.allocations.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public boolean hasMoreRoutes() {
        return this.route != null || this.routeSelector.hasNext();
    }

    public String toString() {
        return this.address.toString();
    }

    public static final class StreamAllocationReference extends WeakReference<StreamAllocation> {
        public final Object callStackTrace;

        StreamAllocationReference(StreamAllocation referent, Object callStackTrace) {
            super(referent);
            this.callStackTrace = callStackTrace;
        }
    }
}
