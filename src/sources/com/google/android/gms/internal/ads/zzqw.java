package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzqw implements zzpv {
    private static final Object zza = new Object();
    private static ExecutorService zzb;
    private static int zzc;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private long zzH;
    private float zzI;
    private ByteBuffer zzJ;
    private int zzK;
    private ByteBuffer zzL;
    private byte[] zzM;
    private int zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private int zzS;
    private zzl zzT;
    private zzqi zzU;
    private long zzV;
    private boolean zzW;
    private boolean zzX;
    private final zzqm zzY;
    private final zzqd zzZ;
    private final zzqa zzd;
    private final zzrg zze;
    private final zzfwu zzf;
    private final zzfwu zzg;
    private final zzei zzh;
    private final zzpz zzi;
    private final ArrayDeque zzj;
    private zzqu zzk;
    private final zzqp zzl;
    private final zzqp zzm;
    private final zzqj zzn;
    private zzov zzo;
    private zzps zzp;
    private zzql zzq;
    private zzql zzr;
    private zzdv zzs;
    private AudioTrack zzt;
    private zzox zzu;
    private zzk zzv;
    private zzqo zzw;
    private zzqo zzx;
    private zzcj zzy;
    private boolean zzz;

    /* synthetic */ zzqw(zzqk zzqkVar, zzqv zzqvVar) {
        zzox zzoxVar;
        zzqm zzqmVar;
        zzqj zzqjVar;
        zzqd zzqdVar;
        zzoxVar = zzqkVar.zza;
        this.zzu = zzoxVar;
        zzqmVar = zzqkVar.zzd;
        this.zzY = zzqmVar;
        int i2 = zzfs.zza;
        zzqjVar = zzqkVar.zzc;
        this.zzn = zzqjVar;
        zzqdVar = zzqkVar.zze;
        zzqdVar.getClass();
        this.zzZ = zzqdVar;
        zzei zzeiVar = new zzei(zzeg.zza);
        this.zzh = zzeiVar;
        zzeiVar.zze();
        this.zzi = new zzpz(new zzqr(this, null));
        zzqa zzqaVar = new zzqa();
        this.zzd = zzqaVar;
        zzrg zzrgVar = new zzrg();
        this.zze = zzrgVar;
        this.zzf = zzfwu.zzo(new zzec(), zzqaVar, zzrgVar);
        this.zzg = zzfwu.zzm(new zzrf());
        this.zzI = 1.0f;
        this.zzv = zzk.zza;
        this.zzS = 0;
        this.zzT = new zzl(0, 0.0f);
        this.zzx = new zzqo(zzcj.zza, 0L, 0L, null);
        this.zzy = zzcj.zza;
        this.zzz = false;
        this.zzj = new ArrayDeque();
        this.zzl = new zzqp(100L);
        this.zzm = new zzqp(100L);
    }

    static /* synthetic */ void zzF(AudioTrack audioTrack, final zzps zzpsVar, Handler handler, final zzpp zzppVar, zzei zzeiVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (zzpsVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqf
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzpn zzpnVar;
                        zzpnVar = ((zzrb) zzps.this).zza.zzc;
                        zzpnVar.zzd(zzppVar);
                    }
                });
            }
            zzeiVar.zze();
            synchronized (zza) {
                int i2 = zzc - 1;
                zzc = i2;
                if (i2 == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
            }
        } catch (Throwable th) {
            if (zzpsVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqf
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzpn zzpnVar;
                        zzpnVar = ((zzrb) zzps.this).zza.zzc;
                        zzpnVar.zzd(zzppVar);
                    }
                });
            }
            zzeiVar.zze();
            synchronized (zza) {
                int i3 = zzc - 1;
                zzc = i3;
                if (i3 == 0) {
                    zzb.shutdown();
                    zzb = null;
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzH() {
        return this.zzr.zzc == 0 ? this.zzA / r0.zzb : this.zzB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzI() {
        zzql zzqlVar = this.zzr;
        if (zzqlVar.zzc != 0) {
            return this.zzD;
        }
        long j2 = this.zzC;
        long j3 = zzqlVar.zzd;
        int i2 = zzfs.zza;
        return ((j2 + j3) - 1) / j3;
    }

    private final AudioTrack zzJ(zzql zzqlVar) throws zzpr {
        try {
            return zzqlVar.zza(this.zzv, this.zzS);
        } catch (zzpr e2) {
            zzps zzpsVar = this.zzp;
            if (zzpsVar != null) {
                zzpsVar.zza(e2);
            }
            throw e2;
        }
    }

    private final void zzK(long j2) {
        zzcj zzcjVar;
        boolean z;
        zzpn zzpnVar;
        if (zzV()) {
            zzqm zzqmVar = this.zzY;
            zzcjVar = this.zzy;
            zzqmVar.zzc(zzcjVar);
        } else {
            zzcjVar = zzcj.zza;
        }
        zzcj zzcjVar2 = zzcjVar;
        this.zzy = zzcjVar2;
        if (zzV()) {
            zzqm zzqmVar2 = this.zzY;
            z = this.zzz;
            zzqmVar2.zzd(z);
        } else {
            z = false;
        }
        this.zzz = z;
        this.zzj.add(new zzqo(zzcjVar2, Math.max(0L, j2), zzfs.zzr(zzI(), this.zzr.zze), null));
        zzQ();
        zzps zzpsVar = this.zzp;
        if (zzpsVar != null) {
            boolean z2 = this.zzz;
            zzpnVar = ((zzrb) zzpsVar).zza.zzc;
            zzpnVar.zzw(z2);
        }
    }

    private final void zzL() {
        if (this.zzr.zzc()) {
            this.zzW = true;
        }
    }

    private final void zzM() {
        if (this.zzP) {
            return;
        }
        this.zzP = true;
        this.zzi.zzc(zzI());
        this.zzt.stop();
    }

    private final void zzN(long j2) throws zzpu {
        ByteBuffer zzb2;
        if (!this.zzs.zzh()) {
            ByteBuffer byteBuffer = this.zzJ;
            if (byteBuffer == null) {
                byteBuffer = zzdy.zza;
            }
            zzR(byteBuffer, j2);
            return;
        }
        while (!this.zzs.zzg()) {
            do {
                zzb2 = this.zzs.zzb();
                if (zzb2.hasRemaining()) {
                    zzR(zzb2, j2);
                } else {
                    ByteBuffer byteBuffer2 = this.zzJ;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.zzs.zze(this.zzJ);
                    }
                }
            } while (!zzb2.hasRemaining());
            return;
        }
    }

    private final void zzO(zzcj zzcjVar) {
        zzqo zzqoVar = new zzqo(zzcjVar, C7963C.TIME_UNSET, C7963C.TIME_UNSET, null);
        if (zzT()) {
            this.zzw = zzqoVar;
        } else {
            this.zzx = zzqoVar;
        }
    }

    private final void zzP() {
        if (zzT()) {
            if (zzfs.zza >= 21) {
                this.zzt.setVolume(this.zzI);
                return;
            }
            AudioTrack audioTrack = this.zzt;
            float f2 = this.zzI;
            audioTrack.setStereoVolume(f2, f2);
        }
    }

    private final void zzQ() {
        zzdv zzdvVar = this.zzr.zzi;
        this.zzs = zzdvVar;
        zzdvVar.zzc();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzR(java.nio.ByteBuffer r8, long r9) throws com.google.android.gms.internal.ads.zzpu {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqw.zzR(java.nio.ByteBuffer, long):void");
    }

    private final boolean zzS() throws zzpu {
        if (!this.zzs.zzh()) {
            ByteBuffer byteBuffer = this.zzL;
            if (byteBuffer == null) {
                return true;
            }
            zzR(byteBuffer, Long.MIN_VALUE);
            return this.zzL == null;
        }
        this.zzs.zzd();
        zzN(Long.MIN_VALUE);
        if (!this.zzs.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.zzL;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    private final boolean zzT() {
        return this.zzt != null;
    }

    private static boolean zzU(AudioTrack audioTrack) {
        return zzfs.zza >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final boolean zzV() {
        zzql zzqlVar = this.zzr;
        if (zzqlVar.zzc != 0) {
            return false;
        }
        int i2 = zzqlVar.zza.zzB;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final int zza(zzam zzamVar) {
        if (!MimeTypes.AUDIO_RAW.equals(zzamVar.zzm)) {
            return this.zzu.zza(zzamVar) != null ? 2 : 0;
        }
        if (zzfs.zzG(zzamVar.zzB)) {
            return zzamVar.zzB != 2 ? 1 : 2;
        }
        zzez.zzf("DefaultAudioSink", "Invalid PCM encoding: " + zzamVar.zzB);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final long zzb(boolean z) {
        long zzo;
        if (!zzT() || this.zzG) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.zzi.zzb(z), zzfs.zzr(zzI(), this.zzr.zze));
        while (!this.zzj.isEmpty() && min >= ((zzqo) this.zzj.getFirst()).zzc) {
            this.zzx = (zzqo) this.zzj.remove();
        }
        zzqo zzqoVar = this.zzx;
        long j2 = min - zzqoVar.zzc;
        if (zzqoVar.zza.equals(zzcj.zza)) {
            zzo = this.zzx.zzb + j2;
        } else if (this.zzj.isEmpty()) {
            zzo = this.zzY.zza(j2) + this.zzx.zzb;
        } else {
            zzqo zzqoVar2 = (zzqo) this.zzj.getFirst();
            zzo = zzqoVar2.zzb - zzfs.zzo(zzqoVar2.zzc - min, this.zzx.zza.zzc);
        }
        zzql zzqlVar = this.zzr;
        zzqm zzqmVar = this.zzY;
        return zzo + zzfs.zzr(zzqmVar.zzb(), zzqlVar.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final zzcj zzc() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final zzpa zzd(zzam zzamVar) {
        return this.zzW ? zzpa.zza : this.zzZ.zza(zzamVar, this.zzv);
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zze(zzam zzamVar, int i2, int[] iArr) throws zzpq {
        int intValue;
        int i3;
        zzdv zzdvVar;
        int intValue2;
        int i4;
        int i5;
        int i6;
        int i7;
        int max;
        int[] iArr2;
        if (MimeTypes.AUDIO_RAW.equals(zzamVar.zzm)) {
            zzef.zzd(zzfs.zzG(zzamVar.zzB));
            i4 = zzfs.zzl(zzamVar.zzB, zzamVar.zzz);
            zzfwr zzfwrVar = new zzfwr();
            int i8 = zzamVar.zzB;
            zzfwrVar.zzh(this.zzf);
            zzfwrVar.zzg(this.zzY.zze());
            zzdv zzdvVar2 = new zzdv(zzfwrVar.zzi());
            if (zzdvVar2.equals(this.zzs)) {
                zzdvVar2 = this.zzs;
            }
            this.zze.zzq(zzamVar.zzC, zzamVar.zzD);
            if (zzfs.zza < 21 && zzamVar.zzz == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i9 = 0; i9 < 6; i9++) {
                    iArr2[i9] = i9;
                }
            } else {
                iArr2 = iArr;
            }
            this.zzd.zzo(iArr2);
            try {
                zzdw zza2 = zzdvVar2.zza(new zzdw(zzamVar.zzA, zzamVar.zzz, zzamVar.zzB));
                intValue = zza2.zzd;
                int i10 = zza2.zzb;
                int i11 = zza2.zzc;
                intValue2 = zzfs.zzg(i11);
                i6 = zzfs.zzl(intValue, i11);
                zzdvVar = zzdvVar2;
                i5 = i10;
                i3 = 0;
            } catch (zzdx e2) {
                throw new zzpq(e2, zzamVar);
            }
        } else {
            zzdv zzdvVar3 = new zzdv(zzfwu.zzl());
            int i12 = zzamVar.zzA;
            zzpa zzpaVar = zzpa.zza;
            Pair zza3 = this.zzu.zza(zzamVar);
            if (zza3 == null) {
                throw new zzpq("Unable to configure passthrough for: ".concat(String.valueOf(String.valueOf(zzamVar))), zzamVar);
            }
            intValue = ((Integer) zza3.first).intValue();
            i3 = 2;
            zzdvVar = zzdvVar3;
            intValue2 = ((Integer) zza3.second).intValue();
            i4 = -1;
            i5 = i12;
            i6 = -1;
        }
        if (intValue == 0) {
            throw new zzpq("Invalid output encoding (mode=" + i3 + ") for: " + String.valueOf(zzamVar), zzamVar);
        }
        if (intValue2 == 0) {
            throw new zzpq("Invalid output channel config (mode=" + i3 + ") for: " + String.valueOf(zzamVar), zzamVar);
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i5, intValue2, intValue);
        zzef.zzf(minBufferSize != -2);
        int i13 = i6 != -1 ? i6 : 1;
        int i14 = zzamVar.zzi;
        int i15 = 250000;
        if (i3 == 0) {
            i7 = i6;
            max = Math.max(zzqy.zza(250000, i5, i13), Math.min(minBufferSize * 4, zzqy.zza(750000, i5, i13)));
        } else if (i3 != 1) {
            if (intValue == 5) {
                i15 = 500000;
            } else if (intValue == 8) {
                i15 = 1000000;
                intValue = 8;
            }
            i7 = i6;
            max = zzfzi.zza((i15 * (i14 != -1 ? zzfzd.zza(i14, 8, RoundingMode.CEILING) : zzqy.zzb(intValue))) / 1000000);
        } else {
            i7 = i6;
            max = zzfzi.zza((zzqy.zzb(intValue) * 50000000) / 1000000);
        }
        this.zzW = false;
        zzql zzqlVar = new zzql(zzamVar, i4, i3, i7, i5, intValue2, intValue, (((Math.max(minBufferSize, max) + i13) - 1) / i13) * i13, zzdvVar, false, false, false);
        if (zzT()) {
            this.zzq = zzqlVar;
        } else {
            this.zzr = zzqlVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzf() {
        if (zzT()) {
            this.zzA = 0L;
            this.zzB = 0L;
            this.zzC = 0L;
            this.zzD = 0L;
            this.zzX = false;
            this.zzE = 0;
            this.zzx = new zzqo(this.zzy, 0L, 0L, null);
            this.zzH = 0L;
            this.zzw = null;
            this.zzj.clear();
            this.zzJ = null;
            this.zzK = 0;
            this.zzL = null;
            this.zzP = false;
            this.zzO = false;
            this.zze.zzp();
            zzQ();
            if (this.zzi.zzi()) {
                this.zzt.pause();
            }
            if (zzU(this.zzt)) {
                zzqu zzquVar = this.zzk;
                zzquVar.getClass();
                zzquVar.zzb(this.zzt);
            }
            if (zzfs.zza < 21 && !this.zzR) {
                this.zzS = 0;
            }
            final zzpp zzb2 = this.zzr.zzb();
            zzql zzqlVar = this.zzq;
            if (zzqlVar != null) {
                this.zzr = zzqlVar;
                this.zzq = null;
            }
            this.zzi.zzd();
            final AudioTrack audioTrack = this.zzt;
            final zzei zzeiVar = this.zzh;
            final zzps zzpsVar = this.zzp;
            zzeiVar.zzc();
            final Handler handler = new Handler(Looper.myLooper());
            synchronized (zza) {
                if (zzb == null) {
                    zzb = zzfs.zzD("ExoPlayer:AudioTrackReleaseThread");
                }
                zzc++;
                zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqe
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzqw.zzF(audioTrack, zzpsVar, handler, zzb2, zzeiVar);
                    }
                });
            }
            this.zzt = null;
        }
        this.zzm.zza();
        this.zzl.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzg() {
        this.zzF = true;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzh() {
        this.zzQ = false;
        if (zzT()) {
            if (this.zzi.zzl() || zzU(this.zzt)) {
                this.zzt.pause();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzi() {
        this.zzQ = true;
        if (zzT()) {
            this.zzi.zzg();
            this.zzt.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzj() throws zzpu {
        if (!this.zzO && zzT() && zzS()) {
            zzM();
            this.zzO = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzk() {
        zzf();
        zzfwu zzfwuVar = this.zzf;
        int size = zzfwuVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzdy) zzfwuVar.get(i2)).zzf();
        }
        zzfwu zzfwuVar2 = this.zzg;
        int size2 = zzfwuVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((zzdy) zzfwuVar2.get(i3)).zzf();
        }
        zzdv zzdvVar = this.zzs;
        if (zzdvVar != null) {
            zzdvVar.zzf();
        }
        this.zzQ = false;
        this.zzW = false;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzl(zzk zzkVar) {
        if (this.zzv.equals(zzkVar)) {
            return;
        }
        this.zzv = zzkVar;
        zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzm(int i2) {
        if (this.zzS != i2) {
            this.zzS = i2;
            this.zzR = i2 != 0;
            zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzn(zzl zzlVar) {
        if (this.zzT.equals(zzlVar)) {
            return;
        }
        if (this.zzt != null) {
            int i2 = this.zzT.zza;
        }
        this.zzT = zzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzo(zzeg zzegVar) {
        this.zzi.zzf(zzegVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzp(zzps zzpsVar) {
        this.zzp = zzpsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzq(int i2, int i3) {
        AudioTrack audioTrack = this.zzt;
        if (audioTrack != null) {
            zzU(audioTrack);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzr(zzcj zzcjVar) {
        this.zzy = new zzcj(Math.max(0.1f, Math.min(zzcjVar.zzc, 8.0f)), Math.max(0.1f, Math.min(zzcjVar.zzd, 8.0f)));
        zzO(zzcjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzs(zzov zzovVar) {
        this.zzo = zzovVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzu(boolean z) {
        this.zzz = z;
        zzO(this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzv(float f2) {
        if (this.zzI != f2) {
            this.zzI = f2;
            zzP();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02e4 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.zzpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzw(java.nio.ByteBuffer r28, long r29, int r31) throws com.google.android.gms.internal.ads.zzpr, com.google.android.gms.internal.ads.zzpu {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqw.zzw(java.nio.ByteBuffer, long, int):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final boolean zzx() {
        return zzT() && this.zzi.zzh(zzI());
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final boolean zzy() {
        if (zzT()) {
            return this.zzO && !zzx();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final boolean zzz(zzam zzamVar) {
        return zza(zzamVar) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpv
    public final void zzt(AudioDeviceInfo audioDeviceInfo) {
        zzqi zzqiVar = audioDeviceInfo == null ? null : new zzqi(audioDeviceInfo);
        this.zzU = zzqiVar;
        AudioTrack audioTrack = this.zzt;
        if (audioTrack != null) {
            zzqg.zza(audioTrack, zzqiVar);
        }
    }
}
