package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
@ParametersAreNonnullByDefault
/* loaded from: classes2.dex */
public abstract class zzcfh implements Releasable {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzcfh(zzcdw zzcdwVar) {
        Context context = zzcdwVar.getContext();
        this.zza = context;
        this.zzb = com.google.android.gms.ads.internal.zzt.zzp().zzc(context, zzcdwVar.zzn().zza);
        this.zzc = new WeakReference(zzcdwVar);
    }

    static /* bridge */ /* synthetic */ void zze(zzcfh zzcfhVar, String str, Map map) {
        zzcdw zzcdwVar = (zzcdw) zzcfhVar.zzc.get();
        if (zzcdwVar != null) {
            zzcdwVar.zzd("onPrecacheEvent", map);
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
    }

    public abstract void zzf();

    public final void zzg(String str, String str2, String str3, String str4) {
        zzcbg.zza.post(new zzcfg(this, str, str2, str3, str4));
    }

    protected final void zzh(String str, String str2, int i2) {
        zzcbg.zza.post(new zzcfe(this, str, str2, i2));
    }

    public final void zzj(String str, String str2, long j2) {
        zzcbg.zza.post(new zzcff(this, str, str2, j2));
    }

    public final void zzn(String str, String str2, int i2, int i3, long j2, long j3, boolean z, int i4, int i5) {
        zzcbg.zza.post(new zzcfd(this, str, str2, i2, i3, j2, j3, z, i4, i5));
    }

    public final void zzo(String str, String str2, long j2, long j3, boolean z, long j4, long j5, long j6, int i2, int i3) {
        zzcbg.zza.post(new zzcfc(this, str, str2, j2, j3, j4, j5, j6, z, i2, i3));
    }

    protected void zzp(int i2) {
    }

    protected void zzq(int i2) {
    }

    protected void zzr(int i2) {
    }

    protected void zzs(int i2) {
    }

    public abstract boolean zzt(String str);

    public boolean zzu(String str, String[] strArr) {
        return zzt(str);
    }

    public boolean zzw(String str, String[] strArr, zzcez zzcezVar) {
        return zzt(str);
    }
}
