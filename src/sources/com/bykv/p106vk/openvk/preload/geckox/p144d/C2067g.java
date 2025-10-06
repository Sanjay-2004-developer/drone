package com.bykv.p106vk.openvk.preload.geckox.p144d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p141b.C2032a;
import com.bykv.p106vk.openvk.preload.geckox.p141b.C2033b;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2014k;
import java.util.List;

/* compiled from: RetryFullDownloadInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.g */
/* loaded from: classes.dex */
public class C2067g extends AbstractC2014k<UpdatePackage, Pair<Uri, UpdatePackage>> {

    /* renamed from: h */
    private int f6678h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2014k
    /* renamed from: a */
    public final boolean mo10938a(Throwable th) {
        C2081b.m11021a("gecko-debug-tag", "full update failed and retry", th);
        if (this.f6678h >= ((UpdatePackage) this.f6552g).getFullPackage().getUrlList().size()) {
            return false;
        }
        return (th instanceof C2032a) || (th instanceof C2033b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2014k
    /* renamed from: a */
    public final /* synthetic */ Pair<Uri, UpdatePackage> mo10937a() {
        UpdatePackage updatePackage = (UpdatePackage) this.f6552g;
        List<String> urlList = updatePackage.getFullPackage().getUrlList();
        int i2 = this.f6678h;
        this.f6678h = i2 + 1;
        return new Pair<>(Uri.parse(urlList.get(i2)), updatePackage);
    }
}
