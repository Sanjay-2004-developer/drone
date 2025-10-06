package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzakj implements zzajy {
    private final zzakz zza;
    private String zzb;
    private zzadk zzc;
    private zzaki zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzakn zzg = new zzakn(32, 128);
    private final zzakn zzh = new zzakn(33, 128);
    private final zzakn zzi = new zzakn(34, 128);
    private final zzakn zzj = new zzakn(39, 128);
    private final zzakn zzk = new zzakn(40, 128);
    private long zzm = C7963C.TIME_UNSET;
    private final zzfj zzn = new zzfj();

    public zzakj(zzakz zzakzVar) {
        this.zza = zzakzVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i2, int i3) {
        this.zzd.zzc(bArr, i2, i3);
        if (!this.zze) {
            this.zzg.zza(bArr, i2, i3);
            this.zzh.zza(bArr, i2, i3);
            this.zzi.zza(bArr, i2, i3);
        }
        this.zzj.zza(bArr, i2, i3);
        this.zzk.zza(bArr, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01aa  */
    @Override // com.google.android.gms.internal.ads.zzajy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.ads.zzfj r32) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakj.zza(com.google.android.gms.internal.ads.zzfj):void");
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzb(zzach zzachVar, zzalk zzalkVar) {
        zzalkVar.zzc();
        this.zzb = zzalkVar.zzb();
        zzadk zzw = zzachVar.zzw(zzalkVar.zza(), 2);
        this.zzc = zzw;
        this.zzd = new zzaki(zzw);
        this.zza.zzb(zzachVar, zzalkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzc(boolean z) {
        zzef.zzb(this.zzc);
        int i2 = zzfs.zza;
        if (z) {
            this.zzd.zza(this.zzl);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzd(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.zzm = j2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zze() {
        this.zzl = 0L;
        this.zzm = C7963C.TIME_UNSET;
        zzgg.zzf(this.zzf);
        this.zzg.zzb();
        this.zzh.zzb();
        this.zzi.zzb();
        this.zzj.zzb();
        this.zzk.zzb();
        zzaki zzakiVar = this.zzd;
        if (zzakiVar != null) {
            zzakiVar.zzd();
        }
    }
}
