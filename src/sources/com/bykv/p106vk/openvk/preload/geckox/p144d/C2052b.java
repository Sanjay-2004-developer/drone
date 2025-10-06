package com.bykv.p106vk.openvk.preload.geckox.p144d;

import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2013j;
import java.util.List;

/* compiled from: FullPatchRetryInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.b */
/* loaded from: classes.dex */
public class C2052b extends AbstractC2013j<UpdatePackage, UpdatePackage> {
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2013j
    /* renamed from: a */
    public final /* synthetic */ String mo10934a(UpdatePackage updatePackage) {
        UpdatePackage updatePackage2 = updatePackage;
        UpdatePackage.Package patch = updatePackage2.getPatch();
        if (patch == null) {
            C2081b.m11022a("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
            return "full";
        }
        List<String> urlList = patch.getUrlList();
        if (urlList == null || urlList.isEmpty()) {
            C2081b.m11022a("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
            return "full";
        }
        C2081b.m11022a("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
        return "patch";
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2013j
    /* renamed from: a */
    public final /* synthetic */ String mo10935a(UpdatePackage updatePackage, Throwable th, String str) {
        UpdatePackage updatePackage2 = updatePackage;
        if ("patch".equals(str)) {
            C2081b.m11022a("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
            return "full";
        }
        throw new RuntimeException("full update failed, caused by:" + th.getMessage(), th);
    }
}
