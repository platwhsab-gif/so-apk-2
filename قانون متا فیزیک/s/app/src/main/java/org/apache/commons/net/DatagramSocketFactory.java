package org.apache.commons.net;

import anywheresoftware.b4a.BA;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

@BA.Hide
/* loaded from: classes.dex */
public interface DatagramSocketFactory {
    DatagramSocket createDatagramSocket() throws SocketException;

    DatagramSocket createDatagramSocket(int i) throws SocketException;

    DatagramSocket createDatagramSocket(int i, InetAddress inetAddress) throws SocketException;
}
