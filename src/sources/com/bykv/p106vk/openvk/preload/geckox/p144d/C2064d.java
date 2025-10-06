package com.bykv.p106vk.openvk.preload.geckox.p144d;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2102j;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LoadLocalChannelVersionInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.d */
/* loaded from: classes.dex */
public class C2064d extends AbstractC2007d<List<String>, List<Pair<String, Long>>> {

    /* renamed from: g */
    private File f6674g;

    /* renamed from: h */
    private String f6675h;

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* synthetic */ Object mo10913a(InterfaceC2003b<List<Pair<String, Long>>> interfaceC2003b, List<String> list) throws Throwable {
        List<String> list2 = list;
        C2081b.m11022a("gecko-debug-tag", "get local channel version:", list2);
        File file = new File(this.f6674g, this.f6675h);
        ArrayList arrayList = new ArrayList();
        for (String str : list2) {
            Long m11069a = C2102j.m11069a(new File(file, str));
            arrayList.add(new Pair<>(str, Long.valueOf(m11069a == null ? 0L : m11069a.longValue())));
        }
        return interfaceC2003b.mo10917a((InterfaceC2003b<List<Pair<String, Long>>>) arrayList);
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        this.f6674g = (File) objArr[0];
        this.f6675h = (String) objArr[1];
    }
}
