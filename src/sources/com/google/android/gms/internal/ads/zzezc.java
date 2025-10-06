package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public abstract class zzezc implements zzeoc {
    protected final zzciq zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzezs zzd;
    private final zzfbl zze;
    private final zzcbt zzf;
    private final ViewGroup zzg;
    private final zzfkk zzh;
    private final zzfeo zzi;

    @Nullable
    private ListenableFuture zzj;

    protected zzezc(Context context, Executor executor, zzciq zzciqVar, zzfbl zzfblVar, zzezs zzezsVar, zzfeo zzfeoVar, zzcbt zzcbtVar) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzciqVar;
        this.zze = zzfblVar;
        this.zzd = zzezsVar;
        this.zzi = zzfeoVar;
        this.zzf = zzcbtVar;
        this.zzg = new FrameLayout(context);
        this.zzh = zzciqVar.zzz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzcxn zzm(zzfbj zzfbjVar) {
        zzezb zzezbVar = (zzezb) zzfbjVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbdc.zzhZ)).booleanValue()) {
            zzcrm zzcrmVar = new zzcrm(this.zzg);
            zzcxp zzcxpVar = new zzcxp();
            zzcxpVar.zze(this.zzb);
            zzcxpVar.zzi(zzezbVar.zza);
            zzcxr zzj = zzcxpVar.zzj();
            zzddw zzddwVar = new zzddw();
            zzddwVar.zzc(this.zzd, this.zzc);
            zzddwVar.zzl(this.zzd, this.zzc);
            return zze(zzcrmVar, zzj, zzddwVar.zzn());
        }
        zzezs zzi = zzezs.zzi(this.zzd);
        zzddw zzddwVar2 = new zzddw();
        zzddwVar2.zzb(zzi, this.zzc);
        zzddwVar2.zzg(zzi, this.zzc);
        zzddwVar2.zzh(zzi, this.zzc);
        zzddwVar2.zzi(zzi, this.zzc);
        zzddwVar2.zzc(zzi, this.zzc);
        zzddwVar2.zzl(zzi, this.zzc);
        zzddwVar2.zzm(zzi);
        zzcrm zzcrmVar2 = new zzcrm(this.zzg);
        zzcxp zzcxpVar2 = new zzcxp();
        zzcxpVar2.zze(this.zzb);
        zzcxpVar2.zzi(zzezbVar.zza);
        return zze(zzcrmVar2, zzcxpVar2.zzj(), zzddwVar2.zzn());
    }

    @Override // com.google.android.gms.internal.ads.zzeoc
    public final boolean zza() {
        ListenableFuture listenableFuture = this.zzj;
        return (listenableFuture == null || listenableFuture.isDone()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045 A[Catch: all -> 0x00f4, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:8:0x0026, B:12:0x0045, B:16:0x0056, B:20:0x005c, B:22:0x006c, B:24:0x0074, B:25:0x0089, B:27:0x00a2, B:29:0x00a6, B:30:0x00af, B:34:0x003e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[Catch: all -> 0x00f4, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:8:0x0026, B:12:0x0045, B:16:0x0056, B:20:0x005c, B:22:0x006c, B:24:0x0074, B:25:0x0089, B:27:0x00a2, B:29:0x00a6, B:30:0x00af, B:34:0x003e), top: B:2:0x0001 }] */
    @Override // com.google.android.gms.internal.ads.zzeoc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean zzb(com.google.android.gms.ads.internal.client.zzl r8, java.lang.String r9, com.google.android.gms.internal.ads.zzeoa r10, com.google.android.gms.internal.ads.zzeob r11) throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzezc.zzb(com.google.android.gms.ads.internal.client.zzl, java.lang.String, com.google.android.gms.internal.ads.zzeoa, com.google.android.gms.internal.ads.zzeob):boolean");
    }

    protected abstract zzcxn zze(zzcrm zzcrmVar, zzcxr zzcxrVar, zzddy zzddyVar);

    final /* synthetic */ void zzk() {
        this.zzd.zzbG(zzffr.zzd(6, null, null));
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzw zzwVar) {
        this.zzi.zzt(zzwVar);
    }
}
