package h6;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class e implements h6.a {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f12024a = Executors.newSingleThreadExecutor();

    private class a implements Callable<Void> {

        /* renamed from: a, reason: collision with root package name */
        private final File f12025a;

        public a(File file) {
            this.f12025a = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws IOException {
            e.this.e(this.f12025a);
            return null;
        }
    }

    private long b(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(File file) throws IOException {
        d.e(file);
        f(d.a(file.getParentFile()));
    }

    private void f(List<File> list) {
        long jB = b(list);
        int size = list.size();
        for (File file : list) {
            if (!d(file, jB, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jB -= length;
                    b6.b.u("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    b6.b.p("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    @Override // h6.a
    public void a(File file) {
        this.f12024a.submit(new a(file));
    }

    protected abstract boolean d(File file, long j8, int i8);
}
