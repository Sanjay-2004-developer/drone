package com.bykv.p106vk.openvk.preload.geckox.p144d.p145a.p146a;

import android.util.Pair;
import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.buffer.stream.C2038a;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.p141b.C2033b;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2099g;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;

/* compiled from: CheckFullSingleFileMD5Interceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.a.a.a */
/* loaded from: classes.dex */
public class C2044a extends AbstractC2007d<Pair<InterfaceC2034a, UpdatePackage>, Pair<File, UpdatePackage>> {
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo10913a(InterfaceC2003b<Pair<File, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC2003b, pair);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC2003b<Pair<File, UpdatePackage>> interfaceC2003b, Pair<InterfaceC2034a, UpdatePackage> pair) throws Throwable {
        C2081b.m11022a("gecko-debug-tag", "start check full single file channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC2034a interfaceC2034a = (InterfaceC2034a) pair.first;
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        interfaceC2034a.mo10971b(0L);
        try {
            C2099g.m11066a(new C2038a(interfaceC2034a), updatePackage.getFullPackage().getMd5());
            interfaceC2034a.mo10965a();
            return interfaceC2003b.mo10917a((InterfaceC2003b<Pair<File, UpdatePackage>>) new Pair<>(interfaceC2034a.mo10975f(), updatePackage));
        } catch (Throwable th) {
            throw new C2033b("check full single file failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
        }
    }
}
