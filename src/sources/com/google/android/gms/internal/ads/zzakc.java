package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzakc {
    private final zzadk zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    public zzakc(zzadk zzadkVar) {
        this.zza = zzadkVar;
    }

    public final void zza(byte[] bArr, int i2, int i3) {
        if (this.zzc) {
            int i4 = this.zzf;
            int i5 = (i2 + 1) - i4;
            if (i5 >= i3) {
                this.zzf = i4 + (i3 - i2);
            } else {
                this.zzd = ((bArr[i5] & 192) >> 6) == 0;
                this.zzc = false;
            }
        }
    }

    public final void zzb(long j2, int i2, boolean z) {
        if (this.zze == 182 && z && this.zzb) {
            long j3 = this.zzh;
            if (j3 != C7963C.TIME_UNSET) {
                long j4 = j2 - this.zzg;
                this.zza.zzt(j3, this.zzd ? 1 : 0, (int) j4, i2, null);
            }
        }
        if (this.zze != 179) {
            this.zzg = j2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc(int r5, long r6) {
        /*
            r4 = this;
            r4.zze = r5
            r0 = 0
            r4.zzd = r0
            r1 = 1
            r2 = 182(0xb6, float:2.55E-43)
            if (r5 == r2) goto L13
            r3 = 179(0xb3, float:2.51E-43)
            if (r5 != r3) goto L11
            r5 = 179(0xb3, float:2.51E-43)
            goto L13
        L11:
            r3 = 0
            goto L14
        L13:
            r3 = 1
        L14:
            r4.zzb = r3
            if (r5 != r2) goto L19
            goto L1a
        L19:
            r1 = 0
        L1a:
            r4.zzc = r1
            r4.zzf = r0
            r4.zzh = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakc.zzc(int, long):void");
    }

    public final void zzd() {
        this.zzb = false;
        this.zzc = false;
        this.zzd = false;
        this.zze = -1;
    }
}
