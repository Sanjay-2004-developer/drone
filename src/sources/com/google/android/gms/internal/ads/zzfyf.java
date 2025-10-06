package com.google.android.gms.internal.ads;

import java.util.AbstractMap;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzfyf extends zzfwu {
    final /* synthetic */ zzfyg zza;

    zzfyf(zzfyg zzfygVar) {
        this.zza = zzfygVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i2) {
        int i3;
        Object[] objArr;
        Object[] objArr2;
        i3 = this.zza.zzc;
        zzfty.zza(i2, i3, "index");
        zzfyg zzfygVar = this.zza;
        objArr = zzfygVar.zzb;
        int i4 = i2 + i2;
        Object obj = objArr[i4];
        obj.getClass();
        objArr2 = zzfygVar.zzb;
        Object obj2 = objArr2[i4 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i2;
        i2 = this.zza.zzc;
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzfwp
    public final boolean zzf() {
        return true;
    }
}
