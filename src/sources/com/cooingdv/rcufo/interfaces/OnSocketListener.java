package com.cooingdv.rcufo.interfaces;

/* loaded from: classes2.dex */
public interface OnSocketListener {
    void onConnected();

    void onReceiver(byte[] bArr);

    void onVideo(byte[] bArr);
}
