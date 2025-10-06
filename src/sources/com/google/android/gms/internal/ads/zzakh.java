package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzakh implements zzajy {
    private final zzakz zza;
    private long zze;
    private String zzg;
    private zzadk zzh;
    private zzakg zzi;
    private boolean zzj;
    private boolean zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzakn zzb = new zzakn(7, 128);
    private final zzakn zzc = new zzakn(8, 128);
    private final zzakn zzd = new zzakn(6, 128);
    private long zzk = C7963C.TIME_UNSET;
    private final zzfj zzm = new zzfj();

    public zzakh(zzakz zzakzVar, boolean z, boolean z2) {
        this.zza = zzakzVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i2, int i3) {
        if (!this.zzj) {
            this.zzb.zza(bArr, i2, i3);
            this.zzc.zza(bArr, i2, i3);
        }
        this.zzd.zza(bArr, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzajy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.ads.zzfj r20) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakh.zza(com.google.android.gms.internal.ads.zzfj):void");
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzb(zzach zzachVar, zzalk zzalkVar) {
        zzalkVar.zzc();
        this.zzg = zzalkVar.zzb();
        zzadk zzw = zzachVar.zzw(zzalkVar.zza(), 2);
        this.zzh = zzw;
        this.zzi = new zzakg(zzw, false, false);
        this.zza.zzb(zzachVar, zzalkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzc(boolean z) {
        zzef.zzb(this.zzh);
        int i2 = zzfs.zza;
        if (z) {
            this.zzi.zza(this.zze);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzd(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.zzk = j2;
        }
        this.zzl |= (i2 & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zze() {
        this.zze = 0L;
        this.zzl = false;
        this.zzk = C7963C.TIME_UNSET;
        zzgg.zzf(this.zzf);
        this.zzb.zzb();
        this.zzc.zzb();
        this.zzd.zzb();
        zzakg zzakgVar = this.zzi;
        if (zzakgVar != null) {
            zzakgVar.zzd();
        }
    }
}
