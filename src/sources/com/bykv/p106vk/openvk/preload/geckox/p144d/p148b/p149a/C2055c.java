package com.bykv.p106vk.openvk.preload.geckox.p144d.p148b.p149a;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;

/* compiled from: RenameFullZipChannelInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.b.a.c */
/* loaded from: classes.dex */
public class C2055c extends AbstractC2007d<Pair<File, UpdatePackage>, Pair<String, Long>> {
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* synthetic */ Object mo10913a(InterfaceC2003b<Pair<String, Long>> interfaceC2003b, Pair<File, UpdatePackage> pair) throws Throwable {
        Pair<File, UpdatePackage> pair2 = pair;
        C2081b.m11022a("gecko-debug-tag", "start active full zip file, channel:", ((UpdatePackage) pair2.second).getChannel());
        File parentFile = ((File) pair2.first).getParentFile();
        long version = ((UpdatePackage) pair2.second).getVersion();
        File file = new File(parentFile.getParentFile(), String.valueOf(version));
        C2095c.m11060a(file);
        if (!parentFile.renameTo(file)) {
            throw new RuntimeException("active full zip file failed:" + parentFile.getAbsolutePath());
        }
        return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<String, Long>>) new Pair<>(((UpdatePackage) pair2.second).getChannel(), Long.valueOf(version)));
    }
}
