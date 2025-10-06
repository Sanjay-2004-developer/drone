package com.bykv.p106vk.openvk.preload.geckox.p144d;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2102j;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LoadLocalChannelVersionInterceptorMulti.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.e */
/* loaded from: classes.dex */
public class C2065e extends AbstractC2007d<String, Map<String, List<Pair<String, Long>>>> {

    /* renamed from: g */
    private File f6676g;

    /* renamed from: h */
    private List<String> f6677h;

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* synthetic */ Object mo10913a(InterfaceC2003b<Map<String, List<Pair<String, Long>>>> interfaceC2003b, String str) throws Throwable {
        Long m11069a;
        C2081b.m11022a("gecko-debug-tag", "get local channel version:", str);
        HashMap hashMap = new HashMap();
        for (String str2 : this.f6677h) {
            File file = new File(this.f6676g, str2);
            String[] list = file.list();
            ArrayList arrayList = new ArrayList();
            if (list != null && list.length > 0) {
                for (String str3 : list) {
                    File file2 = new File(file, str3);
                    if (file2.isDirectory() && (m11069a = C2102j.m11069a(file2)) != null) {
                        arrayList.add(new Pair<>(str3, m11069a));
                    }
                }
            }
            hashMap.put(str2, arrayList);
        }
        return interfaceC2003b.mo10917a((InterfaceC2003b<Map<String, List<Pair<String, Long>>>>) hashMap);
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        this.f6676g = (File) objArr[0];
        this.f6677h = (List) objArr[1];
    }
}
