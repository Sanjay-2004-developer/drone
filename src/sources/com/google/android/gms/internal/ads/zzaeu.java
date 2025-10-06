package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzaeu implements zzace {
    private zzach zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private zzago zzg;
    private zzacf zzh;
    private zzaex zzi;
    private zzail zzj;
    private final zzfj zza = new zzfj(6);
    private long zzf = -1;

    private final int zza(zzacf zzacfVar) throws IOException {
        this.zza.zzD(2);
        ((zzabu) zzacfVar).zzm(this.zza.zzI(), 0, 2, false);
        return this.zza.zzp();
    }

    private final void zzf() {
        zzg(new zzca[0]);
        zzach zzachVar = this.zzb;
        zzachVar.getClass();
        zzachVar.zzD();
        this.zzb.zzO(new zzadd(C7963C.TIME_UNSET, 0L));
        this.zzc = 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x015e  */
    @Override // com.google.android.gms.internal.ads.zzace
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(com.google.android.gms.internal.ads.zzacf r24, com.google.android.gms.internal.ads.zzadb r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaeu.zzb(com.google.android.gms.internal.ads.zzacf, com.google.android.gms.internal.ads.zzadb):int");
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzc(zzach zzachVar) {
        this.zzb = zzachVar;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final boolean zze(zzacf zzacfVar) throws IOException {
        if (zza(zzacfVar) != 65496) {
            return false;
        }
        int zza = zza(zzacfVar);
        this.zzd = zza;
        if (zza == 65504) {
            this.zza.zzD(2);
            zzabu zzabuVar = (zzabu) zzacfVar;
            zzabuVar.zzm(this.zza.zzI(), 0, 2, false);
            zzabuVar.zzl(this.zza.zzp() - 2, false);
            zza = zza(zzacfVar);
            this.zzd = zza;
        }
        if (zza == 65505) {
            zzabu zzabuVar2 = (zzabu) zzacfVar;
            zzabuVar2.zzl(2, false);
            this.zza.zzD(6);
            zzabuVar2.zzm(this.zza.zzI(), 0, 6, false);
            if (this.zza.zzt() == 1165519206 && this.zza.zzp() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzd(long j2, long j3) {
        if (j2 == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzail zzailVar = this.zzj;
            zzailVar.getClass();
            zzailVar.zzd(j2, j3);
        }
    }

    private final void zzg(zzca... zzcaVarArr) {
        zzach zzachVar = this.zzb;
        zzachVar.getClass();
        zzadk zzw = zzachVar.zzw(1024, 4);
        zzak zzakVar = new zzak();
        zzakVar.zzB("image/jpeg");
        zzakVar.zzO(new zzcb(C7963C.TIME_UNSET, zzcaVarArr));
        zzw.zzl(zzakVar.zzac());
    }
}
