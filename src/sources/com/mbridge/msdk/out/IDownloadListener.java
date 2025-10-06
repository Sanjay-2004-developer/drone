package com.mbridge.msdk.out;

/* loaded from: classes3.dex */
public interface IDownloadListener {
    void onEnd(int i2, int i3, String str);

    void onProgressUpdate(int i2);

    void onStart();

    void onStatus(int i2);
}
