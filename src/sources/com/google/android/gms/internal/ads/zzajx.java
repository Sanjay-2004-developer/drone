package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzajx implements zzajy {
    private final List zza;
    private final zzadk[] zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private long zzf = C7963C.TIME_UNSET;

    public zzajx(List list) {
        this.zza = list;
        this.zzb = new zzadk[list.size()];
    }

    private final boolean zzf(zzfj zzfjVar, int i2) {
        if (zzfjVar.zza() == 0) {
            return false;
        }
        if (zzfjVar.zzl() != i2) {
            this.zzc = false;
        }
        this.zzd--;
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zza(zzfj zzfjVar) {
        if (this.zzc) {
            if (this.zzd != 2 || zzf(zzfjVar, 32)) {
                if (this.zzd != 1 || zzf(zzfjVar, 0)) {
                    int zzc = zzfjVar.zzc();
                    int zza = zzfjVar.zza();
                    for (zzadk zzadkVar : this.zzb) {
                        zzfjVar.zzG(zzc);
                        zzadkVar.zzr(zzfjVar, zza);
                    }
                    this.zze += zza;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzb(zzach zzachVar, zzalk zzalkVar) {
        for (int i2 = 0; i2 < this.zzb.length; i2++) {
            zzalh zzalhVar = (zzalh) this.zza.get(i2);
            zzalkVar.zzc();
            zzadk zzw = zzachVar.zzw(zzalkVar.zza(), 3);
            zzak zzakVar = new zzak();
            zzakVar.zzJ(zzalkVar.zzb());
            zzakVar.zzU(MimeTypes.APPLICATION_DVBSUBS);
            zzakVar.zzK(Collections.singletonList(zzalhVar.zzb));
            zzakVar.zzM(zzalhVar.zza);
            zzw.zzl(zzakVar.zzac());
            this.zzb[i2] = zzw;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzc(boolean z) {
        if (this.zzc) {
            if (this.zzf != C7963C.TIME_UNSET) {
                for (zzadk zzadkVar : this.zzb) {
                    zzadkVar.zzt(this.zzf, 1, this.zze, 0, null);
                }
            }
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzd(long j2, int i2) {
        if ((i2 & 4) == 0) {
            return;
        }
        this.zzc = true;
        if (j2 != C7963C.TIME_UNSET) {
            this.zzf = j2;
        }
        this.zze = 0;
        this.zzd = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zze() {
        this.zzc = false;
        this.zzf = C7963C.TIME_UNSET;
    }
}
