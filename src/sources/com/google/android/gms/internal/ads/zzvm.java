package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzvm implements zzui, zzach, zzys, zzyx, zzvy {
    private static final Map zzb;
    private static final zzam zzc;
    private long zzA;
    private boolean zzB;
    private int zzC;
    private boolean zzD;
    private boolean zzE;
    private int zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private boolean zzJ;
    private int zzK;
    private boolean zzL;
    private boolean zzM;
    private final zzyr zzN;
    private final zzyn zzO;
    private final Uri zzd;
    private final zzgq zze;
    private final zzrr zzf;
    private final zzut zzg;
    private final zzrl zzh;
    private final zzvi zzi;
    private final long zzj;
    private final zzza zzk = new zzza("ProgressiveMediaPeriod");
    private final zzvb zzl;
    private final zzei zzm;
    private final Runnable zzn;
    private final Runnable zzo;
    private final Handler zzp;
    private final boolean zzq;
    private zzuh zzr;
    private zzafk zzs;
    private zzvz[] zzt;
    private zzvk[] zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private zzvl zzy;
    private zzade zzz;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        zzb = Collections.unmodifiableMap(hashMap);
        zzak zzakVar = new zzak();
        zzakVar.zzJ("icy");
        zzakVar.zzU("application/x-icy");
        zzc = zzakVar.zzac();
    }

    public zzvm(Uri uri, zzgq zzgqVar, zzvb zzvbVar, zzrr zzrrVar, zzrl zzrlVar, zzyr zzyrVar, zzut zzutVar, zzvi zzviVar, zzyn zzynVar, String str, int i2, long j2) {
        this.zzd = uri;
        this.zze = zzgqVar;
        this.zzf = zzrrVar;
        this.zzh = zzrlVar;
        this.zzN = zzyrVar;
        this.zzg = zzutVar;
        this.zzi = zzviVar;
        this.zzO = zzynVar;
        this.zzj = i2;
        this.zzl = zzvbVar;
        this.zzA = j2;
        this.zzq = j2 != C7963C.TIME_UNSET;
        this.zzm = new zzei(zzeg.zza);
        this.zzn = new Runnable() { // from class: com.google.android.gms.internal.ads.zzvd
            @Override // java.lang.Runnable
            public final void run() {
                zzvm.this.zzU();
            }
        };
        this.zzo = new Runnable() { // from class: com.google.android.gms.internal.ads.zzve
            @Override // java.lang.Runnable
            public final void run() {
                zzvm.this.zzE();
            }
        };
        this.zzp = zzfs.zzw(null);
        this.zzu = new zzvk[0];
        this.zzt = new zzvz[0];
        this.zzI = C7963C.TIME_UNSET;
        this.zzC = 1;
    }

    static /* bridge */ /* synthetic */ void zzC(final zzvm zzvmVar) {
        zzvmVar.zzp.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzvc
            @Override // java.lang.Runnable
            public final void run() {
                zzvm.this.zzF();
            }
        });
    }

    private final int zzQ() {
        int i2 = 0;
        for (zzvz zzvzVar : this.zzt) {
            i2 += zzvzVar.zzd();
        }
        return i2;
    }

    private final long zzR(boolean z) {
        int i2;
        long j2 = Long.MIN_VALUE;
        while (true) {
            zzvz[] zzvzVarArr = this.zzt;
            if (i2 >= zzvzVarArr.length) {
                return j2;
            }
            if (!z) {
                zzvl zzvlVar = this.zzy;
                zzvlVar.getClass();
                i2 = zzvlVar.zzc[i2] ? 0 : i2 + 1;
            }
            j2 = Math.max(j2, zzvzVarArr[i2].zzh());
        }
    }

    private final zzadk zzS(zzvk zzvkVar) {
        int length = this.zzt.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (zzvkVar.equals(this.zzu[i2])) {
                return this.zzt[i2];
            }
        }
        zzvz zzvzVar = new zzvz(this.zzO, this.zzf, this.zzh);
        zzvzVar.zzv(this);
        int i3 = length + 1;
        zzvk[] zzvkVarArr = (zzvk[]) Arrays.copyOf(this.zzu, i3);
        zzvkVarArr[length] = zzvkVar;
        int i4 = zzfs.zza;
        this.zzu = zzvkVarArr;
        zzvz[] zzvzVarArr = (zzvz[]) Arrays.copyOf(this.zzt, i3);
        zzvzVarArr[length] = zzvzVar;
        this.zzt = zzvzVarArr;
        return zzvzVar;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private final void zzT() {
        zzef.zzf(this.zzw);
        this.zzy.getClass();
        this.zzz.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzU() {
        int i2;
        if (this.zzM || this.zzw || !this.zzv || this.zzz == null) {
            return;
        }
        for (zzvz zzvzVar : this.zzt) {
            if (zzvzVar.zzi() == null) {
                return;
            }
        }
        this.zzm.zzc();
        int length = this.zzt.length;
        zzdc[] zzdcVarArr = new zzdc[length];
        boolean[] zArr = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            zzam zzi = this.zzt[i3].zzi();
            zzi.getClass();
            String str = zzi.zzm;
            boolean zzf = zzce.zzf(str);
            boolean z = zzf || zzce.zzg(str);
            zArr[i3] = z;
            this.zzx = z | this.zzx;
            zzafk zzafkVar = this.zzs;
            if (zzafkVar != null) {
                if (zzf || this.zzu[i3].zzb) {
                    zzcb zzcbVar = zzi.zzk;
                    zzcb zzcbVar2 = zzcbVar == null ? new zzcb(C7963C.TIME_UNSET, zzafkVar) : zzcbVar.zzc(zzafkVar);
                    zzak zzb2 = zzi.zzb();
                    zzb2.zzO(zzcbVar2);
                    zzi = zzb2.zzac();
                }
                if (zzf && zzi.zzg == -1 && zzi.zzh == -1 && (i2 = zzafkVar.zza) != -1) {
                    zzak zzb3 = zzi.zzb();
                    zzb3.zzx(i2);
                    zzi = zzb3.zzac();
                }
            }
            zzdcVarArr[i3] = new zzdc(Integer.toString(i3), zzi.zzc(this.zzf.zza(zzi)));
        }
        this.zzy = new zzvl(new zzwl(zzdcVarArr), zArr);
        this.zzw = true;
        zzuh zzuhVar = this.zzr;
        zzuhVar.getClass();
        zzuhVar.zzh(this);
    }

    private final void zzV(int i2) {
        zzT();
        zzvl zzvlVar = this.zzy;
        boolean[] zArr = zzvlVar.zzd;
        if (zArr[i2]) {
            return;
        }
        zzam zzb2 = zzvlVar.zza.zzb(i2).zzb(0);
        this.zzg.zzc(new zzug(1, zzce.zzb(zzb2.zzm), zzb2, 0, null, zzfs.zzt(this.zzH), C7963C.TIME_UNSET));
        zArr[i2] = true;
    }

    private final void zzW(int i2) {
        zzT();
        boolean[] zArr = this.zzy.zzb;
        if (this.zzJ && zArr[i2] && !this.zzt[i2].zzy(false)) {
            this.zzI = 0L;
            this.zzJ = false;
            this.zzE = true;
            this.zzH = 0L;
            this.zzK = 0;
            for (zzvz zzvzVar : this.zzt) {
                zzvzVar.zzq(false);
            }
            zzuh zzuhVar = this.zzr;
            zzuhVar.getClass();
            zzuhVar.zzf(this);
        }
    }

    private final void zzX() {
        zzgv zzgvVar;
        long j2;
        long j3;
        zzvh zzvhVar = new zzvh(this, this.zzd, this.zze, this.zzl, this, this.zzm);
        if (this.zzw) {
            zzef.zzf(zzY());
            long j4 = this.zzA;
            if (j4 != C7963C.TIME_UNSET && this.zzI > j4) {
                this.zzL = true;
                this.zzI = C7963C.TIME_UNSET;
                return;
            }
            zzade zzadeVar = this.zzz;
            zzadeVar.getClass();
            zzvh.zzf(zzvhVar, zzadeVar.zzg(this.zzI).zza.zzc, this.zzI);
            for (zzvz zzvzVar : this.zzt) {
                zzvzVar.zzu(this.zzI);
            }
            this.zzI = C7963C.TIME_UNSET;
        }
        this.zzK = zzQ();
        long zza = this.zzk.zza(zzvhVar, this, zzyr.zza(this.zzC));
        zzgvVar = zzvhVar.zzl;
        zzut zzutVar = this.zzg;
        j2 = zzvhVar.zzb;
        zzub zzubVar = new zzub(j2, zzgvVar, zzgvVar.zza, Collections.emptyMap(), zza, 0L, 0L);
        j3 = zzvhVar.zzk;
        zzutVar.zzg(zzubVar, new zzug(1, -1, null, 0, null, zzfs.zzt(j3), zzfs.zzt(this.zzA)));
    }

    private final boolean zzY() {
        return this.zzI != C7963C.TIME_UNSET;
    }

    private final boolean zzZ() {
        return this.zzE || zzY();
    }

    static /* bridge */ /* synthetic */ long zzr(zzvm zzvmVar, boolean z) {
        return zzvmVar.zzR(true);
    }

    @Override // com.google.android.gms.internal.ads.zzach
    public final void zzD() {
        this.zzv = true;
        this.zzp.post(this.zzn);
    }

    final /* synthetic */ void zzF() {
        this.zzG = true;
    }

    final void zzH() throws IOException {
        this.zzk.zzi(zzyr.zza(this.zzC));
    }

    final void zzI(int i2) throws IOException {
        this.zzt[i2].zzn();
        zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzys
    public final /* bridge */ /* synthetic */ void zzJ(zzyw zzywVar, long j2, long j3, boolean z) {
        zzhr zzhrVar;
        long j4;
        zzgv zzgvVar;
        long j5;
        long unused;
        zzvh zzvhVar = (zzvh) zzywVar;
        zzhrVar = zzvhVar.zzd;
        j4 = zzvhVar.zzb;
        zzgvVar = zzvhVar.zzl;
        zzub zzubVar = new zzub(j4, zzgvVar, zzhrVar.zzh(), zzhrVar.zzi(), j2, j3, zzhrVar.zzg());
        unused = zzvhVar.zzb;
        j5 = zzvhVar.zzk;
        this.zzg.zzd(zzubVar, new zzug(1, -1, null, 0, null, zzfs.zzt(j5), zzfs.zzt(this.zzA)));
        if (z) {
            return;
        }
        for (zzvz zzvzVar : this.zzt) {
            zzvzVar.zzq(false);
        }
        if (this.zzF > 0) {
            zzuh zzuhVar = this.zzr;
            zzuhVar.getClass();
            zzuhVar.zzf(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzys
    public final /* bridge */ /* synthetic */ void zzK(zzyw zzywVar, long j2, long j3) {
        zzhr zzhrVar;
        long j4;
        zzgv zzgvVar;
        long j5;
        zzade zzadeVar;
        long unused;
        if (this.zzA == C7963C.TIME_UNSET && (zzadeVar = this.zzz) != null) {
            boolean zzh = zzadeVar.zzh();
            long zzR = zzR(true);
            long j6 = zzR == Long.MIN_VALUE ? 0L : zzR + WorkRequest.MIN_BACKOFF_MILLIS;
            this.zzA = j6;
            this.zzi.zza(j6, zzh, this.zzB);
        }
        zzvh zzvhVar = (zzvh) zzywVar;
        zzhrVar = zzvhVar.zzd;
        j4 = zzvhVar.zzb;
        zzgvVar = zzvhVar.zzl;
        zzub zzubVar = new zzub(j4, zzgvVar, zzhrVar.zzh(), zzhrVar.zzi(), j2, j3, zzhrVar.zzg());
        unused = zzvhVar.zzb;
        zzut zzutVar = this.zzg;
        j5 = zzvhVar.zzk;
        zzutVar.zze(zzubVar, new zzug(1, -1, null, 0, null, zzfs.zzt(j5), zzfs.zzt(this.zzA)));
        this.zzL = true;
        zzuh zzuhVar = this.zzr;
        zzuhVar.getClass();
        zzuhVar.zzf(this);
    }

    @Override // com.google.android.gms.internal.ads.zzyx
    public final void zzL() {
        for (zzvz zzvzVar : this.zzt) {
            zzvzVar.zzp();
        }
        this.zzl.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzM(zzam zzamVar) {
        this.zzp.post(this.zzn);
    }

    public final void zzN() {
        if (this.zzw) {
            for (zzvz zzvzVar : this.zzt) {
                zzvzVar.zzo();
            }
        }
        this.zzk.zzj(this);
        this.zzp.removeCallbacksAndMessages(null);
        this.zzr = null;
        this.zzM = true;
    }

    @Override // com.google.android.gms.internal.ads.zzach
    public final void zzO(final zzade zzadeVar) {
        this.zzp.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzvf
            @Override // java.lang.Runnable
            public final void run() {
                zzvm.this.zzG(zzadeVar);
            }
        });
    }

    final boolean zzP(int i2) {
        return !zzZ() && this.zzt[i2].zzy(this.zzL);
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zza(long j2, zzmd zzmdVar) {
        zzT();
        if (!this.zzz.zzh()) {
            return 0L;
        }
        zzadc zzg = this.zzz.zzg(j2);
        zzadf zzadfVar = zzg.zza;
        zzadf zzadfVar2 = zzg.zzb;
        long j3 = zzmdVar.zzf;
        if (j3 == 0) {
            if (zzmdVar.zzg == 0) {
                return j2;
            }
            j3 = 0;
        }
        long j4 = zzadfVar.zzb;
        int i2 = zzfs.zza;
        long j5 = j2 - j3;
        long j6 = zzmdVar.zzg;
        long j7 = j2 + j6;
        long j8 = j2 ^ j7;
        long j9 = j6 ^ j7;
        if (((j2 ^ j3) & (j2 ^ j5)) < 0) {
            j5 = Long.MIN_VALUE;
        }
        if ((j8 & j9) < 0) {
            j7 = Long.MAX_VALUE;
        }
        boolean z = j5 <= j4 && j4 <= j7;
        long j10 = zzadfVar2.zzb;
        boolean z2 = j5 <= j10 && j10 <= j7;
        if (z && z2) {
            if (Math.abs(j4 - j2) > Math.abs(j10 - j2)) {
                return j10;
            }
        } else if (!z) {
            return z2 ? j10 : j5;
        }
        return j4;
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final long zzb() {
        long j2;
        zzT();
        if (this.zzL || this.zzF == 0) {
            return Long.MIN_VALUE;
        }
        if (zzY()) {
            return this.zzI;
        }
        if (this.zzx) {
            int length = this.zzt.length;
            j2 = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                zzvl zzvlVar = this.zzy;
                if (zzvlVar.zzb[i2] && zzvlVar.zzc[i2] && !this.zzt[i2].zzx()) {
                    j2 = Math.min(j2, this.zzt[i2].zzh());
                }
            }
        } else {
            j2 = Long.MAX_VALUE;
        }
        if (j2 == Long.MAX_VALUE) {
            j2 = zzR(false);
        }
        return j2 == Long.MIN_VALUE ? this.zzH : j2;
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zzd() {
        if (!this.zzE) {
            return C7963C.TIME_UNSET;
        }
        if (!this.zzL && zzQ() <= this.zzK) {
            return C7963C.TIME_UNSET;
        }
        this.zzE = false;
        return this.zzH;
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zze(long j2) {
        int i2;
        zzT();
        boolean[] zArr = this.zzy.zzb;
        if (true != this.zzz.zzh()) {
            j2 = 0;
        }
        this.zzE = false;
        this.zzH = j2;
        if (zzY()) {
            this.zzI = j2;
            return j2;
        }
        if (this.zzC != 7) {
            int length = this.zzt.length;
            while (i2 < length) {
                zzvz zzvzVar = this.zzt[i2];
                i2 = ((this.zzq ? zzvzVar.zzz(zzvzVar.zza()) : zzvzVar.zzA(j2, false)) || (!zArr[i2] && this.zzx)) ? i2 + 1 : 0;
            }
            return j2;
        }
        this.zzJ = false;
        this.zzI = j2;
        this.zzL = false;
        zzza zzzaVar = this.zzk;
        if (zzzaVar.zzl()) {
            for (zzvz zzvzVar2 : this.zzt) {
                zzvzVar2.zzk();
            }
            this.zzk.zzg();
        } else {
            zzzaVar.zzh();
            for (zzvz zzvzVar3 : this.zzt) {
                zzvzVar3.zzq(false);
            }
        }
        return j2;
    }

    final int zzf(int i2, zzkv zzkvVar, zzib zzibVar, int i3) {
        if (zzZ()) {
            return -3;
        }
        zzV(i2);
        int zze = this.zzt[i2].zze(zzkvVar, zzibVar, i3, this.zzL);
        if (zze == -3) {
            zzW(i2);
        }
        return zze;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r2 == 0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6  */
    @Override // com.google.android.gms.internal.ads.zzui
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zzg(com.google.android.gms.internal.ads.zzxy[] r8, boolean[] r9, com.google.android.gms.internal.ads.zzwa[] r10, boolean[] r11, long r12) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvm.zzg(com.google.android.gms.internal.ads.zzxy[], boolean[], com.google.android.gms.internal.ads.zzwa[], boolean[], long):long");
    }

    final int zzh(int i2, long j2) {
        if (zzZ()) {
            return 0;
        }
        zzV(i2);
        zzvz zzvzVar = this.zzt[i2];
        int zzc2 = zzvzVar.zzc(j2, this.zzL);
        zzvzVar.zzw(zzc2);
        if (zzc2 != 0) {
            return zzc2;
        }
        zzW(i2);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final zzwl zzi() {
        zzT();
        return this.zzy.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final void zzj(long j2, boolean z) {
        if (this.zzq) {
            return;
        }
        zzT();
        if (zzY()) {
            return;
        }
        boolean[] zArr = this.zzy.zzc;
        int length = this.zzt.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.zzt[i2].zzj(j2, false, zArr[i2]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final void zzk() throws IOException {
        zzH();
        if (this.zzL && !this.zzw) {
            throw zzcf.zza("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final void zzl(zzuh zzuhVar, long j2) {
        this.zzr = zzuhVar;
        this.zzm.zze();
        zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final void zzm(long j2) {
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final boolean zzo(zzla zzlaVar) {
        if (this.zzL) {
            return false;
        }
        zzza zzzaVar = this.zzk;
        if (zzzaVar.zzk() || this.zzJ) {
            return false;
        }
        if (this.zzw && this.zzF == 0) {
            return false;
        }
        boolean zze = this.zzm.zze();
        if (zzzaVar.zzl()) {
            return zze;
        }
        zzX();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final boolean zzp() {
        return this.zzk.zzl() && this.zzm.zzd();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    @Override // com.google.android.gms.internal.ads.zzys
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.ads.zzyu zzu(com.google.android.gms.internal.ads.zzyw r22, long r23, long r25, java.io.IOException r27, int r28) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvm.zzu(com.google.android.gms.internal.ads.zzyw, long, long, java.io.IOException, int):com.google.android.gms.internal.ads.zzyu");
    }

    final zzadk zzv() {
        return zzS(new zzvk(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzach
    public final zzadk zzw(int i2, int i3) {
        return zzS(new zzvk(i2, false));
    }

    final /* synthetic */ void zzE() {
        if (this.zzM) {
            return;
        }
        zzuh zzuhVar = this.zzr;
        zzuhVar.getClass();
        zzuhVar.zzf(this);
    }

    final /* synthetic */ void zzG(zzade zzadeVar) {
        this.zzz = this.zzs == null ? zzadeVar : new zzadd(C7963C.TIME_UNSET, 0L);
        if (zzadeVar.zza() == C7963C.TIME_UNSET && this.zzA != C7963C.TIME_UNSET) {
            this.zzz = new zzvg(this, this.zzz);
        }
        this.zzA = this.zzz.zza();
        boolean z = false;
        if (!this.zzG && zzadeVar.zza() == C7963C.TIME_UNSET) {
            z = true;
        }
        this.zzB = z;
        this.zzC = true == z ? 7 : 1;
        this.zzi.zza(this.zzA, zzadeVar.zzh(), this.zzB);
        if (this.zzw) {
            return;
        }
        zzU();
    }
}
