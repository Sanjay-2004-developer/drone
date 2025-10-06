package com.mbridge.msdk.foundation.same.net;

/* compiled from: IListener.java */
/* loaded from: classes3.dex */
public interface e<T> {
    void onCancel();

    void onError(com.mbridge.msdk.foundation.same.net.b.a aVar);

    void onFinish();

    void onNetworking();

    void onPreExecute();

    void onProgressChange(long j2, long j3);

    void onRetry();

    void onSuccess(l<T> lVar);
}
