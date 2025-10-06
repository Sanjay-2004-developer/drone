package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import org.objectweb.asm.Opcodes;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzalc {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzfq zza = new zzfq(0);
    private long zzf = C7963C.TIME_UNSET;
    private long zzg = C7963C.TIME_UNSET;
    private long zzh = C7963C.TIME_UNSET;
    private final zzfj zzb = new zzfj();

    zzalc(int i2) {
    }

    private final int zze(zzacf zzacfVar) {
        byte[] bArr = zzfs.zzf;
        int length = bArr.length;
        this.zzb.zzE(bArr, 0);
        this.zzc = true;
        zzacfVar.zzj();
        return 0;
    }

    public final int zza(zzacf zzacfVar, zzadb zzadbVar, int i2) throws IOException {
        if (i2 <= 0) {
            zze(zzacfVar);
            return 0;
        }
        boolean z = this.zze;
        long j2 = C7963C.TIME_UNSET;
        if (!z) {
            long zzd = zzacfVar.zzd();
            int min = (int) Math.min(112800L, zzd);
            long j3 = zzd - min;
            if (zzacfVar.zzf() == j3) {
                this.zzb.zzD(min);
                zzacfVar.zzj();
                ((zzabu) zzacfVar).zzm(this.zzb.zzI(), 0, min, false);
                zzfj zzfjVar = this.zzb;
                int zzc = zzfjVar.zzc();
                int zzd2 = zzfjVar.zzd();
                int i3 = zzd2 - 188;
                while (true) {
                    if (i3 < zzc) {
                        break;
                    }
                    byte[] zzI = zzfjVar.zzI();
                    int i4 = -4;
                    int i5 = 0;
                    while (true) {
                        if (i4 > 4) {
                            break;
                        }
                        int i6 = (i4 * Opcodes.NEWARRAY) + i3;
                        if (i6 < zzc || i6 >= zzd2 || zzI[i6] != 71) {
                            i5 = 0;
                        } else {
                            i5++;
                            if (i5 == 5) {
                                long zzb = zzalm.zzb(zzfjVar, i3, i2);
                                if (zzb != C7963C.TIME_UNSET) {
                                    j2 = zzb;
                                    break;
                                }
                            }
                        }
                        i4++;
                    }
                    i3--;
                }
                this.zzg = j2;
                this.zze = true;
                return 0;
            }
            zzadbVar.zza = j3;
        } else {
            if (this.zzg == C7963C.TIME_UNSET) {
                zze(zzacfVar);
                return 0;
            }
            if (this.zzd) {
                long j4 = this.zzf;
                if (j4 == C7963C.TIME_UNSET) {
                    zze(zzacfVar);
                    return 0;
                }
                zzfq zzfqVar = this.zza;
                long zzb2 = zzfqVar.zzb(this.zzg) - zzfqVar.zzb(j4);
                this.zzh = zzb2;
                if (zzb2 < 0) {
                    zzez.zzf("TsDurationReader", "Invalid duration: " + zzb2 + ". Using TIME_UNSET instead.");
                    this.zzh = C7963C.TIME_UNSET;
                }
                zze(zzacfVar);
                return 0;
            }
            int min2 = (int) Math.min(112800L, zzacfVar.zzd());
            if (zzacfVar.zzf() == 0) {
                this.zzb.zzD(min2);
                zzacfVar.zzj();
                ((zzabu) zzacfVar).zzm(this.zzb.zzI(), 0, min2, false);
                zzfj zzfjVar2 = this.zzb;
                int zzc2 = zzfjVar2.zzc();
                int zzd3 = zzfjVar2.zzd();
                while (true) {
                    if (zzc2 >= zzd3) {
                        break;
                    }
                    if (zzfjVar2.zzI()[zzc2] == 71) {
                        long zzb3 = zzalm.zzb(zzfjVar2, zzc2, i2);
                        if (zzb3 != C7963C.TIME_UNSET) {
                            j2 = zzb3;
                            break;
                        }
                    }
                    zzc2++;
                }
                this.zzf = j2;
                this.zzd = true;
                return 0;
            }
            zzadbVar.zza = 0L;
        }
        return 1;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzfq zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
