package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import org.objectweb.asm.Opcodes;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzaka implements zzajy {
    private static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zzb;
    private zzadk zzc;
    private final zzaln zzd;
    private final zzfj zze;
    private final zzakn zzf;
    private final boolean[] zzg;
    private final zzajz zzh;
    private long zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;

    public zzaka() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c8  */
    @Override // com.google.android.gms.internal.ads.zzajy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.ads.zzfj r21) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaka.zza(com.google.android.gms.internal.ads.zzfj):void");
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzb(zzach zzachVar, zzalk zzalkVar) {
        zzalkVar.zzc();
        this.zzb = zzalkVar.zzb();
        this.zzc = zzachVar.zzw(zzalkVar.zza(), 2);
        zzaln zzalnVar = this.zzd;
        if (zzalnVar != null) {
            zzalnVar.zzb(zzachVar, zzalkVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzc(boolean z) {
        zzef.zzb(this.zzc);
        if (z) {
            boolean z2 = this.zzp;
            long j2 = this.zzi - this.zzn;
            this.zzc.zzt(this.zzo, z2 ? 1 : 0, (int) j2, 0, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzd(long j2, int i2) {
        this.zzm = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zze() {
        zzgg.zzf(this.zzg);
        this.zzh.zzb();
        zzakn zzaknVar = this.zzf;
        if (zzaknVar != null) {
            zzaknVar.zzb();
        }
        this.zzi = 0L;
        this.zzj = false;
        this.zzm = C7963C.TIME_UNSET;
        this.zzo = C7963C.TIME_UNSET;
    }

    zzaka(zzaln zzalnVar) {
        zzfj zzfjVar;
        this.zzd = zzalnVar;
        this.zzg = new boolean[4];
        this.zzh = new zzajz(128);
        if (zzalnVar != null) {
            this.zzf = new zzakn(Opcodes.GETSTATIC, 128);
            zzfjVar = new zzfj();
        } else {
            zzfjVar = null;
            this.zzf = null;
        }
        this.zze = zzfjVar;
        this.zzm = C7963C.TIME_UNSET;
        this.zzo = C7963C.TIME_UNSET;
    }
}
