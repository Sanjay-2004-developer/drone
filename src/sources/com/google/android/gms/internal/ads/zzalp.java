package com.google.android.gms.internal.ads;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import org.objectweb.asm.Opcodes;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzalp implements zzalq {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, Opcodes.D2L, 157, Opcodes.LRETURN, Opcodes.ARRAYLENGTH, 209, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzach zzc;
    private final zzadk zzd;
    private final zzalt zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzfj zzh;
    private final int zzi;
    private final zzam zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzalp(zzach zzachVar, zzadk zzadkVar, zzalt zzaltVar) throws zzcf {
        this.zzc = zzachVar;
        this.zzd = zzadkVar;
        this.zze = zzaltVar;
        int max = Math.max(1, zzaltVar.zzc / 10);
        this.zzi = max;
        zzfj zzfjVar = new zzfj(zzaltVar.zzf);
        zzfjVar.zzj();
        int zzj = zzfjVar.zzj();
        this.zzf = zzj;
        int i2 = zzaltVar.zzb;
        int i3 = (((zzaltVar.zzd - (i2 * 4)) * 8) / (zzaltVar.zze * i2)) + 1;
        if (zzj != i3) {
            throw zzcf.zza("Expected frames per block: " + i3 + "; got: " + zzj, null);
        }
        int i4 = zzfs.zza;
        int i5 = ((max + zzj) - 1) / zzj;
        this.zzg = new byte[zzaltVar.zzd * i5];
        this.zzh = new zzfj(i5 * (zzj + zzj) * i2);
        int i6 = ((zzaltVar.zzc * zzaltVar.zzd) * 8) / zzj;
        zzak zzakVar = new zzak();
        zzakVar.zzU(MimeTypes.AUDIO_RAW);
        zzakVar.zzx(i6);
        zzakVar.zzQ(i6);
        zzakVar.zzN((max + max) * i2);
        zzakVar.zzy(zzaltVar.zzb);
        zzakVar.zzV(zzaltVar.zzc);
        zzakVar.zzP(2);
        this.zzj = zzakVar.zzac();
    }

    private final int zzd(int i2) {
        int i3 = this.zze.zzb;
        return i2 / (i3 + i3);
    }

    private final int zze(int i2) {
        return (i2 + i2) * this.zze.zzb;
    }

    private final void zzf(int i2) {
        long zzs = this.zzl + zzfs.zzs(this.zzn, 1000000L, this.zze.zzc, RoundingMode.FLOOR);
        int zze = zze(i2);
        this.zzd.zzt(zzs, 1, zze, this.zzm - zze, null);
        this.zzn += i2;
        this.zzm -= zze;
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final void zza(int i2, long j2) {
        this.zzc.zzO(new zzalw(this.zze, this.zzf, i2, j2));
        this.zzd.zzl(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final void zzb(long j2) {
        this.zzk = 0;
        this.zzl = j2;
        this.zzm = 0;
        this.zzn = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003c -> B:3:0x0021). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzalq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzacf r21, long r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalp.zzc(com.google.android.gms.internal.ads.zzacf, long):boolean");
    }
}
