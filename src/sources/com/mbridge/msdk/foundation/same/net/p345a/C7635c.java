package com.mbridge.msdk.foundation.same.net.p345a;

import com.mbridge.msdk.foundation.same.net.p350f.C7652b;
import java.io.ByteArrayOutputStream;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;

/* compiled from: DefaultCronetCallback.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.a.c */
/* loaded from: classes3.dex */
public final class C7635c extends UrlRequest.Callback {

    /* renamed from: a */
    ByteArrayOutputStream f20649a = null;

    /* renamed from: b */
    WritableByteChannel f20650b = null;

    /* renamed from: c */
    C7652b f20651c = null;

    /* renamed from: d */
    AtomicBoolean f20652d = new AtomicBoolean(false);

    /* renamed from: e */
    BlockingQueue<C7634b> f20653e;

    public C7635c(BlockingQueue<C7634b> blockingQueue) {
        this.f20653e = blockingQueue;
    }
}
