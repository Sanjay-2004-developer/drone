package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.work.WorkRequest;
import com.amazon.device.ads.DtbConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzzw extends zzss implements zzaaw {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, DtbConstants.DEFAULT_PLAYER_HEIGHT};
    private static boolean zzc;
    private static boolean zzd;
    private int zzA;
    private long zzB;
    private zzdu zzC;
    private zzdu zzD;
    private boolean zzE;
    private boolean zzF;
    private int zzG;
    private zzaaa zzH;
    private zzaay zzI;
    private final Context zze;
    private final zzaai zzf;
    private final zzaaz zzg;
    private final zzaat zzh;
    private final boolean zzi;
    private zzzs zzj;
    private boolean zzk;
    private boolean zzl;
    private Surface zzm;
    private zzzz zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private int zzu;
    private int zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzzw(Context context, zzsj zzsjVar, zzsu zzsuVar, long j2, boolean z, Handler handler, zzaau zzaauVar, int i2, float f2) {
        super(2, zzsjVar, zzsuVar, false, 30.0f);
        zzzv zzzvVar = new zzzv(null);
        Context applicationContext = context.getApplicationContext();
        this.zze = applicationContext;
        this.zzf = new zzaai(applicationContext);
        this.zzh = new zzaat(handler, zzaauVar);
        this.zzg = new zzzm(context, new zzzg(zzzvVar), this);
        this.zzi = "NVIDIA".equals(zzfs.zzc);
        this.zzs = C7963C.TIME_UNSET;
        this.zzp = 1;
        this.zzC = zzdu.zza;
        this.zzG = 0;
        this.zzq = 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x04c4, code lost:
    
        if (r13.equals("deb") != false) goto L506;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x07a4, code lost:
    
        if (r10 != 0) goto L515;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected static final boolean zzaR(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 2930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzzw.zzaR(java.lang.String):boolean");
    }

    private static long zzaS(long j2, long j3, long j4, boolean z, float f2, zzeg zzegVar) {
        long j5 = (long) ((j4 - j2) / f2);
        return z ? j5 - (zzfs.zzq(SystemClock.elapsedRealtime()) - j3) : j5;
    }

    private static List zzaT(Context context, zzsu zzsuVar, zzam zzamVar, boolean z, boolean z2) throws zztb {
        if (zzamVar.zzm == null) {
            return zzfwu.zzl();
        }
        if (zzfs.zza >= 26 && "video/dolby-vision".equals(zzamVar.zzm) && !zzzr.zza(context)) {
            List zzf = zzth.zzf(zzsuVar, zzamVar, z, z2);
            if (!zzf.isEmpty()) {
                return zzf;
            }
        }
        return zzth.zzh(zzsuVar, zzamVar, z, z2);
    }

    private final void zzaU(int i2) {
        this.zzq = Math.min(this.zzq, i2);
        int i3 = zzfs.zza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaV() {
        Surface surface = this.zzm;
        if (surface == null || this.zzq == 3) {
            return;
        }
        this.zzq = 3;
        this.zzh.zzq(surface);
        this.zzo = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaW(zzdu zzduVar) {
        if (zzduVar.equals(zzdu.zza) || zzduVar.equals(this.zzD)) {
            return;
        }
        this.zzD = zzduVar;
        this.zzh.zzt(zzduVar);
    }

    private final void zzaX() {
        zzdu zzduVar = this.zzD;
        if (zzduVar != null) {
            this.zzh.zzt(zzduVar);
        }
    }

    private final void zzaY() {
        Surface surface = this.zzm;
        zzzz zzzzVar = this.zzn;
        if (surface == zzzzVar) {
            this.zzm = null;
        }
        if (zzzzVar != null) {
            zzzzVar.release();
            this.zzn = null;
        }
    }

    private final void zzaZ(zzsk zzskVar, int i2, long j2, long j3) {
        if (zzfs.zza >= 21) {
            zzaN(zzskVar, i2, j2, j3);
        } else {
            zzaM(zzskVar, i2, j2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0075, code lost:
    
        if (r3.equals("video/av01") != false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int zzab(com.google.android.gms.internal.ads.zzsn r10, com.google.android.gms.internal.ads.zzam r11) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzzw.zzab(com.google.android.gms.internal.ads.zzsn, com.google.android.gms.internal.ads.zzam):int");
    }

    protected static int zzac(zzsn zzsnVar, zzam zzamVar) {
        if (zzamVar.zzn == -1) {
            return zzab(zzsnVar, zzamVar);
        }
        int size = zzamVar.zzo.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) zzamVar.zzo.get(i3)).length;
        }
        return zzamVar.zzn + i2;
    }

    private static boolean zzba(long j2) {
        return j2 < -30000;
    }

    private final boolean zzbb(long j2, long j3) {
        if (this.zzs != C7963C.TIME_UNSET) {
            return false;
        }
        boolean z = zzbd() == 2;
        int i2 = this.zzq;
        if (i2 == 0) {
            return z;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return j2 >= zzar();
        }
        if (i2 != 3) {
            throw new IllegalStateException();
        }
        zzh();
        return z && zzba(j3) && zzfs.zzq(SystemClock.elapsedRealtime()) - this.zzy > 100000;
    }

    private final boolean zzbc(zzsn zzsnVar) {
        if (zzfs.zza < 23 || zzaR(zzsnVar.zza)) {
            return false;
        }
        return !zzsnVar.zzf || zzzz.zzb(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzik
    protected final void zzA() {
        try {
            super.zzA();
            this.zzF = false;
            if (this.zzn != null) {
                zzaY();
            }
        } catch (Throwable th) {
            this.zzF = false;
            if (this.zzn != null) {
                zzaY();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzik
    protected final void zzB() {
        this.zzu = 0;
        zzh();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.zzt = elapsedRealtime;
        this.zzy = zzfs.zzq(elapsedRealtime);
        this.zzz = 0L;
        this.zzA = 0;
        this.zzf.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzik
    protected final void zzC() {
        this.zzs = C7963C.TIME_UNSET;
        if (this.zzu > 0) {
            zzh();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.zzh.zzd(this.zzu, elapsedRealtime - this.zzt);
            this.zzu = 0;
            this.zzt = elapsedRealtime;
        }
        int i2 = this.zzA;
        if (i2 != 0) {
            this.zzh.zzr(this.zzz, i2);
            this.zzz = 0L;
            this.zzA = 0;
        }
        this.zzf.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzik, com.google.android.gms.internal.ads.zzlz
    public final void zzK(float f2, float f3) throws zzit {
        super.zzK(f2, f3);
        this.zzf.zze(f2);
        zzaay zzaayVar = this.zzI;
        if (zzaayVar != null) {
            zzaayVar.zzl(f2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz, com.google.android.gms.internal.ads.zzmb
    public final String zzS() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzlz
    public final void zzT(long j2, long j3) throws zzit {
        super.zzT(j2, j3);
        zzaay zzaayVar = this.zzI;
        if (zzaayVar != null) {
            zzaayVar.zzi(j2, j3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzlz
    public final boolean zzU() {
        return super.zzU() && this.zzI == null;
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzlz
    public final boolean zzV() {
        zzaay zzaayVar;
        zzzz zzzzVar;
        if (super.zzV() && (((zzaayVar = this.zzI) == null || zzaayVar.zzq()) && (this.zzq == 3 || (((zzzzVar = this.zzn) != null && this.zzm == zzzzVar) || zzas() == null)))) {
            this.zzs = C7963C.TIME_UNSET;
            return true;
        }
        if (this.zzs == C7963C.TIME_UNSET) {
            return false;
        }
        zzh();
        if (SystemClock.elapsedRealtime() < this.zzs) {
            return true;
        }
        this.zzs = C7963C.TIME_UNSET;
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final float zzX(float f2, zzam zzamVar, zzam[] zzamVarArr) {
        float f3 = -1.0f;
        for (zzam zzamVar2 : zzamVarArr) {
            float f4 = zzamVar2.zzt;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f) {
            return -1.0f;
        }
        return f3 * f2;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final int zzY(zzsu zzsuVar, zzam zzamVar) throws zztb {
        boolean z;
        if (!zzce.zzg(zzamVar.zzm)) {
            return 128;
        }
        int i2 = 1;
        int i3 = 0;
        boolean z2 = zzamVar.zzp != null;
        List zzaT = zzaT(this.zze, zzsuVar, zzamVar, z2, false);
        if (z2 && zzaT.isEmpty()) {
            zzaT = zzaT(this.zze, zzsuVar, zzamVar, false, false);
        }
        if (!zzaT.isEmpty()) {
            if (zzaH(zzamVar)) {
                zzsn zzsnVar = (zzsn) zzaT.get(0);
                boolean zze = zzsnVar.zze(zzamVar);
                if (!zze) {
                    for (int i4 = 1; i4 < zzaT.size(); i4++) {
                        zzsn zzsnVar2 = (zzsn) zzaT.get(i4);
                        if (zzsnVar2.zze(zzamVar)) {
                            zzsnVar = zzsnVar2;
                            z = false;
                            zze = true;
                            break;
                        }
                    }
                }
                z = true;
                int i5 = true != zze ? 3 : 4;
                int i6 = true != zzsnVar.zzf(zzamVar) ? 8 : 16;
                int i7 = true != zzsnVar.zzg ? 0 : 64;
                int i8 = true != z ? 0 : 128;
                if (zzfs.zza >= 26 && "video/dolby-vision".equals(zzamVar.zzm) && !zzzr.zza(this.zze)) {
                    i8 = 256;
                }
                if (zze) {
                    List zzaT2 = zzaT(this.zze, zzsuVar, zzamVar, z2, true);
                    if (!zzaT2.isEmpty()) {
                        zzsn zzsnVar3 = (zzsn) zzth.zzi(zzaT2, zzamVar).get(0);
                        if (zzsnVar3.zze(zzamVar) && zzsnVar3.zzf(zzamVar)) {
                            i3 = 32;
                        }
                    }
                }
                return i5 | i6 | i3 | i7 | i8;
            }
            i2 = 2;
        }
        return i2 | 128;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final zzim zzZ(zzsn zzsnVar, zzam zzamVar, zzam zzamVar2) {
        int i2;
        int i3;
        zzim zzb2 = zzsnVar.zzb(zzamVar, zzamVar2);
        int i4 = zzb2.zze;
        zzzs zzzsVar = this.zzj;
        zzzsVar.getClass();
        if (zzamVar2.zzr > zzzsVar.zza || zzamVar2.zzs > zzzsVar.zzb) {
            i4 |= 256;
        }
        if (zzac(zzsnVar, zzamVar2) > zzzsVar.zzc) {
            i4 |= 64;
        }
        String str = zzsnVar.zza;
        if (i4 != 0) {
            i3 = i4;
            i2 = 0;
        } else {
            i2 = zzb2.zzd;
            i3 = 0;
        }
        return new zzim(str, zzamVar, zzamVar2, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzaA() {
        super.zzaA();
        this.zzw = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final boolean zzaG(zzsn zzsnVar) {
        return this.zzm != null || zzbc(zzsnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaaw
    public final void zzaK() {
        zzh();
        this.zzy = zzfs.zzq(SystemClock.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.ads.zzaaw
    public final void zzaL(long j2) {
        this.zzf.zzd(j2);
    }

    protected final void zzaM(zzsk zzskVar, int i2, long j2) {
        int i3 = zzfs.zza;
        Trace.beginSection("releaseOutputBuffer");
        zzskVar.zzn(i2, true);
        Trace.endSection();
        this.zza.zze++;
        this.zzv = 0;
        if (this.zzI == null) {
            zzh();
            this.zzy = zzfs.zzq(SystemClock.elapsedRealtime());
            zzaW(this.zzC);
            zzaV();
        }
    }

    protected final void zzaN(zzsk zzskVar, int i2, long j2, long j3) {
        int i3 = zzfs.zza;
        Trace.beginSection("releaseOutputBuffer");
        zzskVar.zzm(i2, j3);
        Trace.endSection();
        this.zza.zze++;
        this.zzv = 0;
        if (this.zzI == null) {
            zzh();
            this.zzy = zzfs.zzq(SystemClock.elapsedRealtime());
            zzaW(this.zzC);
            zzaV();
        }
    }

    protected final void zzaO(zzsk zzskVar, int i2, long j2) {
        int i3 = zzfs.zza;
        Trace.beginSection("skipVideoBuffer");
        zzskVar.zzn(i2, false);
        Trace.endSection();
        this.zza.zzf++;
    }

    protected final void zzaP(int i2, int i3) {
        zzil zzilVar = this.zza;
        zzilVar.zzh += i2;
        int i4 = i2 + i3;
        zzilVar.zzg += i4;
        this.zzu += i4;
        int i5 = this.zzv + i4;
        this.zzv = i5;
        zzilVar.zzi = Math.max(i5, zzilVar.zzi);
    }

    protected final void zzaQ(long j2) {
        zzil zzilVar = this.zza;
        zzilVar.zzk += j2;
        zzilVar.zzl++;
        this.zzz += j2;
        this.zzA++;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final zzim zzaa(zzkv zzkvVar) throws zzit {
        zzim zzaa = super.zzaa(zzkvVar);
        zzam zzamVar = zzkvVar.zza;
        zzamVar.getClass();
        this.zzh.zzf(zzamVar, zzaa);
        return zzaa;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0110, code lost:
    
        if (true == r12) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0112, code lost:
    
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0115, code lost:
    
        if (true == r12) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0117, code lost:
    
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x011b, code lost:
    
        r3 = new android.graphics.Point(r13, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0114, code lost:
    
        r13 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025d  */
    @Override // com.google.android.gms.internal.ads.zzss
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final com.google.android.gms.internal.ads.zzsi zzad(com.google.android.gms.internal.ads.zzsn r20, com.google.android.gms.internal.ads.zzam r21, android.media.MediaCrypto r22, float r23) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzzw.zzad(com.google.android.gms.internal.ads.zzsn, com.google.android.gms.internal.ads.zzam, android.media.MediaCrypto, float):com.google.android.gms.internal.ads.zzsi");
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final List zzae(zzsu zzsuVar, zzam zzamVar, boolean z) throws zztb {
        return zzth.zzi(zzaT(this.zze, zzsuVar, zzamVar, false, false), zzamVar);
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzaf(zzib zzibVar) throws zzit {
        if (this.zzl) {
            ByteBuffer byteBuffer = zzibVar.zzf;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s2 = byteBuffer.getShort();
                short s3 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s2 == 60 && s3 == 1 && b3 == 4) {
                    if (b4 == 0 || b4 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zzsk zzas = zzas();
                        zzas.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        zzas.zzp(bundle);
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzag(Exception exc) {
        zzez.zzd("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzh.zzs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzah(String str, zzsi zzsiVar, long j2, long j3) {
        this.zzh.zza(str, j2, j3);
        this.zzk = zzaR(str);
        zzsn zzau = zzau();
        zzau.getClass();
        boolean z = false;
        if (zzfs.zza >= 29 && MimeTypes.VIDEO_VP9.equals(zzau.zzb)) {
            MediaCodecInfo.CodecProfileLevel[] zzh = zzau.zzh();
            int length = zzh.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (zzh[i2].profile == 16384) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        this.zzl = z;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzai(String str) {
        this.zzh.zzb(str);
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzaj(zzam zzamVar, MediaFormat mediaFormat) {
        zzsk zzas = zzas();
        if (zzas != null) {
            zzas.zzq(this.zzp);
        }
        mediaFormat.getClass();
        int i2 = 0;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f2 = zzamVar.zzv;
        if (zzfs.zza >= 21) {
            int i3 = zzamVar.zzu;
            if (i3 == 90 || i3 == 270) {
                f2 = 1.0f / f2;
                int i4 = integer2;
                integer2 = integer;
                integer = i4;
            }
        } else if (this.zzI == null) {
            i2 = zzamVar.zzu;
        }
        this.zzC = new zzdu(integer, integer2, i2, f2);
        this.zzf.zzc(zzamVar.zzt);
        zzaay zzaayVar = this.zzI;
        if (zzaayVar != null) {
            zzak zzb2 = zzamVar.zzb();
            zzb2.zzab(integer);
            zzb2.zzH(integer2);
            zzb2.zzT(i2);
            zzb2.zzR(f2);
            zzaayVar.zzg(1, zzb2.zzac());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaaw
    public final long zzak(long j2, long j3, long j4, float f2) {
        long zzaS = zzaS(j3, j4, j2, zzbd() == 2, f2, zzh());
        if (zzba(zzaS)) {
            return -2L;
        }
        if (zzbb(j3, zzaS)) {
            return -1L;
        }
        if (zzbd() != 2 || j3 == this.zzr || zzaS > 50000) {
            return -3L;
        }
        zzh();
        return this.zzf.zza(System.nanoTime() + (zzaS * 1000));
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzal() {
        zzaU(2);
        if (this.zzg.zzi()) {
            this.zzg.zzf(zzaq());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final zzsl zzat(Throwable th, zzsn zzsnVar) {
        return new zzzp(th, zzsnVar, this.zzm);
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzaw(long j2) {
        super.zzaw(j2);
        this.zzw--;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzax(zzib zzibVar) throws zzit {
        this.zzw++;
        int i2 = zzfs.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final void zzay(zzam zzamVar) throws zzit {
        if (this.zzE && !this.zzF && !this.zzg.zzi()) {
            try {
                this.zzg.zzc(zzamVar);
                this.zzg.zzf(zzaq());
                zzaaa zzaaaVar = this.zzH;
                if (zzaaaVar != null) {
                    this.zzg.zzh(zzaaaVar);
                }
            } catch (zzaax e2) {
                throw zzi(e2, zzamVar, false, 7000);
            }
        }
        if (this.zzI == null && this.zzg.zzi()) {
            zzaay zza = this.zzg.zza();
            this.zzI = zza;
            zza.zzj(new zzzq(this), zzgbr.zzb());
        }
        this.zzF = true;
    }

    @Override // com.google.android.gms.internal.ads.zzik, com.google.android.gms.internal.ads.zzlz
    public final void zzs() {
        if (this.zzq == 0) {
            this.zzq = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzik
    protected final void zzw() {
        this.zzD = null;
        zzaU(0);
        this.zzo = false;
        try {
            super.zzw();
        } finally {
            this.zzh.zzc(this.zza);
            this.zzh.zzt(zzdu.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzik
    protected final void zzx(boolean z, boolean z2) throws zzit {
        super.zzx(z, z2);
        zzm();
        this.zzh.zze(this.zza);
        this.zzq = z2 ? 1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzss, com.google.android.gms.internal.ads.zzik
    protected final void zzy(long j2, boolean z) throws zzit {
        zzaay zzaayVar = this.zzI;
        if (zzaayVar != null) {
            zzaayVar.zzd();
        }
        super.zzy(j2, z);
        if (this.zzg.zzi()) {
            this.zzg.zzf(zzaq());
        }
        zzaU(1);
        this.zzf.zzf();
        this.zzx = C7963C.TIME_UNSET;
        this.zzr = C7963C.TIME_UNSET;
        this.zzv = 0;
        this.zzs = C7963C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzik
    protected final void zzz() {
        if (this.zzg.zzi()) {
            this.zzg.zzd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [android.view.Surface] */
    @Override // com.google.android.gms.internal.ads.zzik, com.google.android.gms.internal.ads.zzlu
    public final void zzt(int i2, Object obj) throws zzit {
        Surface surface;
        if (i2 != 1) {
            if (i2 == 7) {
                obj.getClass();
                zzaaa zzaaaVar = (zzaaa) obj;
                this.zzH = zzaaaVar;
                this.zzg.zzh(zzaaaVar);
                return;
            }
            if (i2 == 10) {
                obj.getClass();
                int intValue = ((Integer) obj).intValue();
                if (this.zzG != intValue) {
                    this.zzG = intValue;
                    return;
                }
                return;
            }
            if (i2 == 4) {
                obj.getClass();
                int intValue2 = ((Integer) obj).intValue();
                this.zzp = intValue2;
                zzsk zzas = zzas();
                if (zzas != null) {
                    zzas.zzq(intValue2);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                zzaai zzaaiVar = this.zzf;
                obj.getClass();
                zzaaiVar.zzj(((Integer) obj).intValue());
                return;
            }
            if (i2 == 13) {
                obj.getClass();
                this.zzg.zzg((List) obj);
                this.zzE = true;
                return;
            } else {
                if (i2 != 14) {
                    return;
                }
                obj.getClass();
                zzfk zzfkVar = (zzfk) obj;
                if (!this.zzg.zzi() || zzfkVar.zzb() == 0 || zzfkVar.zza() == 0 || (surface = this.zzm) == null) {
                    return;
                }
                this.zzg.zze(surface, zzfkVar);
                return;
            }
        }
        zzzz zzzzVar = obj instanceof Surface ? (Surface) obj : null;
        if (zzzzVar == null) {
            zzzz zzzzVar2 = this.zzn;
            if (zzzzVar2 != null) {
                zzzzVar = zzzzVar2;
            } else {
                zzsn zzau = zzau();
                if (zzau != null && zzbc(zzau)) {
                    zzzzVar = zzzz.zza(this.zze, zzau.zzf);
                    this.zzn = zzzzVar;
                }
            }
        }
        if (this.zzm == zzzzVar) {
            if (zzzzVar == null || zzzzVar == this.zzn) {
                return;
            }
            zzaX();
            Surface surface2 = this.zzm;
            if (surface2 == null || !this.zzo) {
                return;
            }
            this.zzh.zzq(surface2);
            return;
        }
        this.zzm = zzzzVar;
        this.zzf.zzi(zzzzVar);
        this.zzo = false;
        int zzbd = zzbd();
        zzsk zzas2 = zzas();
        zzzz zzzzVar3 = zzzzVar;
        if (zzas2 != null) {
            zzzzVar3 = zzzzVar;
            if (!this.zzg.zzi()) {
                zzzz zzzzVar4 = zzzzVar;
                if (zzfs.zza >= 23) {
                    if (zzzzVar != null) {
                        zzzzVar4 = zzzzVar;
                        if (!this.zzk) {
                            zzas2.zzo(zzzzVar);
                            zzzzVar3 = zzzzVar;
                        }
                    } else {
                        zzzzVar4 = null;
                    }
                }
                zzaz();
                zzav();
                zzzzVar3 = zzzzVar4;
            }
        }
        if (zzzzVar3 == null || zzzzVar3 == this.zzn) {
            this.zzD = null;
            zzaU(1);
            if (this.zzg.zzi()) {
                this.zzg.zzb();
                return;
            }
            return;
        }
        zzaX();
        zzaU(1);
        if (zzbd == 2) {
            this.zzs = C7963C.TIME_UNSET;
        }
        if (this.zzg.zzi()) {
            this.zzg.zze(zzzzVar3, zzfk.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzss
    protected final boolean zzan(long j2, long j3, zzsk zzskVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, zzam zzamVar) throws zzit {
        int zzd2;
        zzskVar.getClass();
        if (this.zzr == C7963C.TIME_UNSET) {
            this.zzr = j2;
        }
        if (j4 != this.zzx) {
            if (this.zzI == null) {
                this.zzf.zzd(j4);
            }
            this.zzx = j4;
        }
        long zzaq = j4 - zzaq();
        if (z && !z2) {
            zzaO(zzskVar, i2, zzaq);
            return true;
        }
        boolean z3 = zzbd() == 2;
        long zzaS = zzaS(j2, j3, j4, z3, zzap(), zzh());
        if (this.zzm != this.zzn) {
            zzaay zzaayVar = this.zzI;
            if (zzaayVar != null) {
                zzaayVar.zzi(j2, j3);
                long zza = this.zzI.zza(zzaq, z2);
                if (zza != C7963C.TIME_UNSET) {
                    zzaZ(zzskVar, i2, zzaq, zza);
                    return true;
                }
            } else {
                if (zzbb(j2, zzaS)) {
                    zzh();
                    zzaZ(zzskVar, i2, zzaq, System.nanoTime());
                    zzaQ(zzaS);
                    return true;
                }
                if (z3 && j2 != this.zzr) {
                    zzh();
                    long nanoTime = System.nanoTime();
                    long zza2 = this.zzf.zza((zzaS * 1000) + nanoTime);
                    long j5 = this.zzs;
                    long j6 = (zza2 - nanoTime) / 1000;
                    if (j6 >= -500000 || z2 || (zzd2 = zzd(j2)) == 0) {
                        if (zzba(j6) && !z2) {
                            if (j5 != C7963C.TIME_UNSET) {
                                zzaO(zzskVar, i2, zzaq);
                            } else {
                                int i5 = zzfs.zza;
                                Trace.beginSection("dropVideoBuffer");
                                zzskVar.zzn(i2, false);
                                Trace.endSection();
                                zzaP(0, 1);
                            }
                            zzaQ(j6);
                            return true;
                        }
                        if (zzfs.zza >= 21) {
                            if (j6 >= 50000) {
                                return false;
                            }
                            if (zza2 == this.zzB) {
                                zzaO(zzskVar, i2, zzaq);
                            } else {
                                zzaN(zzskVar, i2, zzaq, zza2);
                            }
                            zzaQ(j6);
                            this.zzB = zza2;
                            return true;
                        }
                        if (j6 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                            return false;
                        }
                        if (j6 > 11000) {
                            try {
                                Thread.sleep(((-10000) + j6) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        zzaM(zzskVar, i2, zzaq);
                        zzaQ(j6);
                        return true;
                    }
                    if (j5 != C7963C.TIME_UNSET) {
                        zzil zzilVar = this.zza;
                        zzilVar.zzd += zzd2;
                        zzilVar.zzf += this.zzw;
                    } else {
                        this.zza.zzj++;
                        zzaP(zzd2, this.zzw);
                    }
                    zzaC();
                    zzaay zzaayVar2 = this.zzI;
                    if (zzaayVar2 != null) {
                        zzaayVar2.zzd();
                    }
                }
            }
        } else if (zzba(zzaS)) {
            zzaO(zzskVar, i2, zzaq);
            zzaQ(zzaS);
            return true;
        }
        return false;
    }
}
