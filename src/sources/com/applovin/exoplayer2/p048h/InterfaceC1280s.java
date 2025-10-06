package com.applovin.exoplayer2.p048h;

import android.net.Uri;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.h.s */
/* loaded from: classes.dex */
public interface InterfaceC1280s {

    /* renamed from: com.applovin.exoplayer2.h.s$a */
    public interface a {
        InterfaceC1280s createProgressiveMediaExtractor();
    }

    /* renamed from: a */
    int mo4934a(C1191u c1191u) throws IOException;

    /* renamed from: a */
    void mo4935a(InterfaceC1362g interfaceC1362g, Uri uri, Map<String, List<String>> map, long j2, long j3, InterfaceC1176j interfaceC1176j) throws IOException;

    /* renamed from: kK */
    void mo4936kK();

    /* renamed from: kL */
    long mo4937kL();

    /* renamed from: o */
    void mo4938o(long j2, long j3);

    void release();
}
