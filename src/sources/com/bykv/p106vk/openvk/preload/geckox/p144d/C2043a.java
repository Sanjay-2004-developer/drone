package com.bykv.p106vk.openvk.preload.geckox.p144d;

import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2001a;

/* compiled from: FileTypeBranchInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.a */
/* loaded from: classes.dex */
public class C2043a extends AbstractC2001a<UpdatePackage, UpdatePackage> {
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2001a
    /* renamed from: a */
    public final /* synthetic */ String mo10914a(UpdatePackage updatePackage) {
        int packageType = updatePackage.getPackageType();
        if (packageType == 0) {
            return "branch_zip";
        }
        if (packageType == 1) {
            return "branch_single_file";
        }
        throw new RuntimeException("unknow file type: ".concat(String.valueOf(packageType)));
    }
}
