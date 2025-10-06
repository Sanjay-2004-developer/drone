package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzkt implements Handler.Callback, zzuh, zzyd, zzlq, zziq, zzlt {
    private boolean zzB;
    private boolean zzE;
    private int zzF;
    private zzks zzG;
    private long zzH;
    private int zzI;
    private boolean zzJ;
    private zzit zzK;
    private final zzje zzM;
    private final zzio zzN;
    private final zzlz[] zza;
    private final Set zzb;
    private final zzmb[] zzc;
    private final zzye zzd;
    private final zzyf zze;
    private final zzkw zzf;
    private final zzym zzg;
    private final zzeq zzh;
    private final HandlerThread zzi;
    private final Looper zzj;
    private final zzcz zzk;
    private final zzcx zzl;
    private final long zzm;
    private final zzir zzn;
    private final ArrayList zzo;
    private final zzeg zzp;
    private final zzlf zzq;
    private final zzlr zzr;
    private final long zzs;
    private zzmd zzt;
    private zzls zzu;
    private zzkr zzv;
    private boolean zzw;
    private boolean zzy;
    private boolean zzz;
    private int zzC = 0;
    private boolean zzD = false;
    private boolean zzx = false;
    private long zzL = C7963C.TIME_UNSET;
    private long zzA = C7963C.TIME_UNSET;

    public zzkt(zzlz[] zzlzVarArr, zzye zzyeVar, zzyf zzyfVar, zzkw zzkwVar, zzym zzymVar, int i2, boolean z, zzmj zzmjVar, zzmd zzmdVar, zzio zzioVar, long j2, boolean z2, Looper looper, zzeg zzegVar, zzje zzjeVar, zzov zzovVar, Looper looper2) {
        this.zzM = zzjeVar;
        this.zza = zzlzVarArr;
        this.zzd = zzyeVar;
        this.zze = zzyfVar;
        this.zzf = zzkwVar;
        this.zzg = zzymVar;
        int i3 = 0;
        this.zzt = zzmdVar;
        this.zzN = zzioVar;
        this.zzs = j2;
        this.zzp = zzegVar;
        this.zzm = zzkwVar.zza();
        zzkwVar.zzf();
        zzls zzg = zzls.zzg(zzyfVar);
        this.zzu = zzg;
        this.zzv = new zzkr(zzg);
        int length = zzlzVarArr.length;
        this.zzc = new zzmb[2];
        zzma zzc = zzyeVar.zzc();
        while (true) {
            int length2 = zzlzVarArr.length;
            if (i3 >= 2) {
                this.zzn = new zzir(this, zzegVar);
                this.zzo = new ArrayList();
                this.zzb = Collections.newSetFromMap(new IdentityHashMap());
                this.zzk = new zzcz();
                this.zzl = new zzcx();
                zzyeVar.zzr(this, zzymVar);
                this.zzJ = true;
                zzeq zzb = zzegVar.zzb(looper, null);
                this.zzq = new zzlf(zzmjVar, zzb);
                this.zzr = new zzlr(this, zzmjVar, zzb, zzovVar);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.zzi = handlerThread;
                handlerThread.start();
                Looper looper3 = handlerThread.getLooper();
                this.zzj = looper3;
                this.zzh = zzegVar.zzb(looper3, this);
                return;
            }
            zzlzVarArr[i3].zzu(i3, zzovVar, zzegVar);
            this.zzc[i3] = zzlzVarArr[i3].zzl();
            this.zzc[i3].zzJ(zzc);
            i3++;
        }
    }

    private final void zzA() throws zzit {
        int length = this.zza.length;
        zzB(new boolean[2], this.zzq.zze().zzf());
    }

    private final void zzB(boolean[] zArr, long j2) throws zzit {
        zzlc zze = this.zzq.zze();
        zzyf zzi = zze.zzi();
        int i2 = 0;
        while (true) {
            int length = this.zza.length;
            if (i2 >= 2) {
                break;
            }
            if (!zzi.zzb(i2) && this.zzb.remove(this.zza[i2])) {
                this.zza[i2].zzG();
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            int length2 = this.zza.length;
            if (i3 >= 2) {
                zze.zzg = true;
                return;
            }
            if (zzi.zzb(i3)) {
                boolean z = zArr[i3];
                zzlz zzlzVar = this.zza[i3];
                if (!zzae(zzlzVar)) {
                    zzlf zzlfVar = this.zzq;
                    zzlc zze2 = zzlfVar.zze();
                    boolean z2 = zze2 == zzlfVar.zzd();
                    zzyf zzi2 = zze2.zzi();
                    zzmc zzmcVar = zzi2.zzb[i3];
                    zzam[] zzaj = zzaj(zzi2.zzc[i3]);
                    boolean z3 = zzah() && this.zzu.zze == 3;
                    boolean z4 = !z && z3;
                    this.zzF++;
                    this.zzb.add(zzlzVar);
                    zzlzVar.zzr(zzmcVar, zzaj, zze2.zzc[i3], this.zzH, z4, z2, j2, zze2.zze(), zze2.zzf.zza);
                    zzlzVar.zzt(11, new zzkm(this));
                    this.zzn.zze(zzlzVar);
                    if (z3) {
                        zzlzVar.zzM();
                    }
                }
            }
            i3++;
        }
    }

    private final void zzC(IOException iOException, int i2) {
        zzlf zzlfVar = this.zzq;
        zzit zzc = zzit.zzc(iOException, i2);
        zzlc zzd = zzlfVar.zzd();
        if (zzd != null) {
            zzc = zzc.zza(zzd.zzf.zza);
        }
        zzez.zzd("ExoPlayerImplInternal", "Playback error", zzc);
        zzV(false, false);
        this.zzu = this.zzu.zzd(zzc);
    }

    private final void zzD(boolean z) {
        zzlc zzc = this.zzq.zzc();
        zzuk zzukVar = zzc == null ? this.zzu.zzb : zzc.zzf.zza;
        boolean z2 = !this.zzu.zzk.equals(zzukVar);
        if (z2) {
            this.zzu = this.zzu.zza(zzukVar);
        }
        zzls zzlsVar = this.zzu;
        zzlsVar.zzp = zzc == null ? zzlsVar.zzr : zzc.zzc();
        this.zzu.zzq = zzs();
        if ((z2 || z) && zzc != null && zzc.zzd) {
            zzY(zzc.zzf.zza, zzc.zzh(), zzc.zzi());
        }
    }

    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0378: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:131:0x0378 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0392  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzE(com.google.android.gms.internal.ads.zzda r31, boolean r32) throws com.google.android.gms.internal.ads.zzit {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzE(com.google.android.gms.internal.ads.zzda, boolean):void");
    }

    private final void zzF(zzcj zzcjVar, boolean z) throws zzit {
        zzG(zzcjVar, zzcjVar.zzc, true, z);
    }

    private final void zzG(zzcj zzcjVar, float f2, boolean z, boolean z2) throws zzit {
        int i2;
        zzkt zzktVar = this;
        if (z) {
            if (z2) {
                zzktVar.zzv.zza(1);
            }
            zzls zzlsVar = zzktVar.zzu;
            zzda zzdaVar = zzlsVar.zza;
            zzuk zzukVar = zzlsVar.zzb;
            long j2 = zzlsVar.zzc;
            long j3 = zzlsVar.zzd;
            int i3 = zzlsVar.zze;
            zzit zzitVar = zzlsVar.zzf;
            boolean z3 = zzlsVar.zzg;
            zzwl zzwlVar = zzlsVar.zzh;
            zzyf zzyfVar = zzlsVar.zzi;
            List list = zzlsVar.zzj;
            zzuk zzukVar2 = zzlsVar.zzk;
            boolean z4 = zzlsVar.zzl;
            int i4 = zzlsVar.zzm;
            long j4 = zzlsVar.zzp;
            long j5 = zzlsVar.zzq;
            long j6 = zzlsVar.zzr;
            long j7 = zzlsVar.zzs;
            boolean z5 = zzlsVar.zzo;
            zzktVar = this;
            zzktVar.zzu = new zzls(zzdaVar, zzukVar, j2, j3, i3, zzitVar, z3, zzwlVar, zzyfVar, list, zzukVar2, z4, i4, zzcjVar, j4, j5, j6, j7, false);
        }
        float f3 = zzcjVar.zzc;
        zzlc zzd = zzktVar.zzq.zzd();
        while (true) {
            i2 = 0;
            if (zzd == null) {
                break;
            }
            zzxy[] zzxyVarArr = zzd.zzi().zzc;
            int length = zzxyVarArr.length;
            while (i2 < length) {
                zzxy zzxyVar = zzxyVarArr[i2];
                i2++;
            }
            zzd = zzd.zzg();
        }
        zzlz[] zzlzVarArr = zzktVar.zza;
        int length2 = zzlzVarArr.length;
        while (i2 < 2) {
            zzlz zzlzVar = zzlzVarArr[i2];
            if (zzlzVar != null) {
                zzlzVar.zzK(f2, zzcjVar.zzc);
            }
            i2++;
        }
    }

    private final void zzH() {
        long zze;
        long j2;
        boolean z = false;
        if (zzad()) {
            zzlc zzc = this.zzq.zzc();
            long zzt = zzt(zzc.zzd());
            if (zzc == this.zzq.zzd()) {
                zze = this.zzH;
                j2 = zzc.zze();
            } else {
                zze = this.zzH - zzc.zze();
                j2 = zzc.zzf.zzb;
            }
            long j3 = zze - j2;
            boolean zzg = this.zzf.zzg(j3, zzt, this.zzn.zzc().zzc);
            if (zzg || zzt >= 500000 || this.zzm <= 0) {
                z = zzg;
            } else {
                this.zzq.zzd().zza.zzj(this.zzu.zzr, false);
                z = this.zzf.zzg(j3, zzt, this.zzn.zzc().zzc);
            }
        }
        this.zzB = z;
        if (z) {
            this.zzq.zzc().zzk(this.zzH, this.zzn.zzc().zzc, this.zzA);
        }
        zzX();
    }

    private final void zzI() {
        boolean z;
        this.zzv.zzc(this.zzu);
        z = this.zzv.zzg;
        if (z) {
            zzje zzjeVar = this.zzM;
            zzjeVar.zza.zzT(this.zzv);
            this.zzv = new zzkr(this.zzu);
        }
    }

    private final void zzJ() throws zzit {
        int i2;
        float f2 = this.zzn.zzc().zzc;
        zzlf zzlfVar = this.zzq;
        zzlc zze = zzlfVar.zze();
        boolean z = true;
        for (zzlc zzd = zzlfVar.zzd(); zzd != null && zzd.zzd; zzd = zzd.zzg()) {
            zzyf zzj = zzd.zzj(f2, this.zzu.zza);
            zzyf zzi = zzd.zzi();
            boolean z2 = false;
            if (zzi != null) {
                if (zzi.zzc.length == zzj.zzc.length) {
                    for (int i3 = 0; i3 < zzj.zzc.length; i3++) {
                        if (zzj.zza(zzi, i3)) {
                        }
                    }
                    if (zzd != zze) {
                        z2 = true;
                    }
                    z &= z2;
                }
            }
            if (z) {
                zzlf zzlfVar2 = this.zzq;
                zzlc zzd2 = zzlfVar2.zzd();
                boolean zzm = zzlfVar2.zzm(zzd2);
                int length = this.zza.length;
                boolean[] zArr = new boolean[2];
                long zzb = zzd2.zzb(zzj, this.zzu.zzr, zzm, zArr);
                zzls zzlsVar = this.zzu;
                boolean z3 = (zzlsVar.zze == 4 || zzb == zzlsVar.zzr) ? false : true;
                zzls zzlsVar2 = this.zzu;
                i2 = 2;
                this.zzu = zzy(zzlsVar2.zzb, zzb, zzlsVar2.zzc, zzlsVar2.zzd, z3, 5);
                if (z3) {
                    zzN(zzb);
                }
                int length2 = this.zza.length;
                boolean[] zArr2 = new boolean[2];
                int i4 = 0;
                while (true) {
                    zzlz[] zzlzVarArr = this.zza;
                    int length3 = zzlzVarArr.length;
                    if (i4 >= 2) {
                        break;
                    }
                    zzlz zzlzVar = zzlzVarArr[i4];
                    boolean zzae = zzae(zzlzVar);
                    zArr2[i4] = zzae;
                    zzwa zzwaVar = zzd2.zzc[i4];
                    if (zzae) {
                        if (zzwaVar != zzlzVar.zzo()) {
                            zzz(zzlzVar);
                        } else if (zArr[i4]) {
                            zzlzVar.zzH(this.zzH);
                        }
                    }
                    i4++;
                }
                zzB(zArr2, this.zzH);
            } else {
                i2 = 2;
                this.zzq.zzm(zzd);
                if (zzd.zzd) {
                    zzd.zza(zzj, Math.max(zzd.zzf.zzb, this.zzH - zzd.zze()), false);
                }
            }
            zzD(true);
            if (this.zzu.zze != 4) {
                zzH();
                zzZ();
                this.zzh.zzi(i2);
                return;
            }
            return;
        }
    }

    private final void zzK() throws zzit {
        zzJ();
        zzQ(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzL(boolean r33, boolean r34, boolean r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzL(boolean, boolean, boolean, boolean):void");
    }

    private final void zzM() {
        zzlc zzd = this.zzq.zzd();
        boolean z = false;
        if (zzd != null && zzd.zzf.zzh && this.zzx) {
            z = true;
        }
        this.zzy = z;
    }

    private final void zzN(long j2) throws zzit {
        zzlc zzd = this.zzq.zzd();
        long zze = j2 + (zzd == null ? 1000000000000L : zzd.zze());
        this.zzH = zze;
        this.zzn.zzf(zze);
        zzlz[] zzlzVarArr = this.zza;
        int length = zzlzVarArr.length;
        for (int i2 = 0; i2 < 2; i2++) {
            zzlz zzlzVar = zzlzVarArr[i2];
            if (zzae(zzlzVar)) {
                zzlzVar.zzH(this.zzH);
            }
        }
        for (zzlc zzd2 = this.zzq.zzd(); zzd2 != null; zzd2 = zzd2.zzg()) {
            for (zzxy zzxyVar : zzd2.zzi().zzc) {
            }
        }
    }

    private final void zzO(zzda zzdaVar, zzda zzdaVar2) {
        if (zzdaVar.zzo() && zzdaVar2.zzo()) {
            return;
        }
        int size = this.zzo.size() - 1;
        if (size < 0) {
            Collections.sort(this.zzo);
            return;
        }
        zzkq zzkqVar = (zzkq) this.zzo.get(size);
        Object obj = zzkqVar.zzb;
        zzlv zzlvVar = zzkqVar.zza;
        int i2 = zzfs.zza;
        zzlv zzlvVar2 = zzkqVar.zza;
        throw null;
    }

    private final void zzP(long j2, long j3) {
        this.zzh.zzj(2, j2 + j3);
    }

    private final void zzQ(boolean z) throws zzit {
        zzuk zzukVar = this.zzq.zzd().zzf.zza;
        long zzv = zzv(zzukVar, this.zzu.zzr, true, false);
        if (zzv != this.zzu.zzr) {
            zzls zzlsVar = this.zzu;
            this.zzu = zzy(zzukVar, zzv, zzlsVar.zzc, zzlsVar.zzd, z, 5);
        }
    }

    private final void zzR(zzcj zzcjVar) {
        this.zzh.zzf(16);
        this.zzn.zzg(zzcjVar);
    }

    private final void zzS(boolean z, int i2, boolean z2, int i3) throws zzit {
        this.zzv.zza(z2 ? 1 : 0);
        this.zzv.zzb(i3);
        this.zzu = this.zzu.zzc(z, i2);
        zzab(false, false);
        for (zzlc zzd = this.zzq.zzd(); zzd != null; zzd = zzd.zzg()) {
            for (zzxy zzxyVar : zzd.zzi().zzc) {
            }
        }
        if (!zzah()) {
            zzW();
            zzZ();
            return;
        }
        int i4 = this.zzu.zze;
        if (i4 == 3) {
            zzU();
            this.zzh.zzi(2);
        } else if (i4 == 2) {
            this.zzh.zzi(2);
        }
    }

    private final void zzT(int i2) {
        zzls zzlsVar = this.zzu;
        if (zzlsVar.zze != i2) {
            if (i2 != 2) {
                this.zzL = C7963C.TIME_UNSET;
            }
            this.zzu = zzlsVar.zze(i2);
        }
    }

    private final void zzU() throws zzit {
        zzab(false, false);
        this.zzn.zzh();
        zzlz[] zzlzVarArr = this.zza;
        int length = zzlzVarArr.length;
        for (int i2 = 0; i2 < 2; i2++) {
            zzlz zzlzVar = zzlzVarArr[i2];
            if (zzae(zzlzVar)) {
                zzlzVar.zzM();
            }
        }
    }

    private final void zzV(boolean z, boolean z2) {
        zzL(z || !this.zzE, false, true, false);
        this.zzv.zza(z2 ? 1 : 0);
        this.zzf.zzd();
        zzT(1);
    }

    private final void zzW() throws zzit {
        this.zzn.zzi();
        zzlz[] zzlzVarArr = this.zza;
        int length = zzlzVarArr.length;
        for (int i2 = 0; i2 < 2; i2++) {
            zzlz zzlzVar = zzlzVarArr[i2];
            if (zzae(zzlzVar)) {
                zzal(zzlzVar);
            }
        }
    }

    private final void zzX() {
        zzlc zzc = this.zzq.zzc();
        boolean z = this.zzB || (zzc != null && zzc.zza.zzp());
        zzls zzlsVar = this.zzu;
        if (z != zzlsVar.zzg) {
            zzda zzdaVar = zzlsVar.zza;
            zzuk zzukVar = zzlsVar.zzb;
            long j2 = zzlsVar.zzc;
            long j3 = zzlsVar.zzd;
            int i2 = zzlsVar.zze;
            zzit zzitVar = zzlsVar.zzf;
            zzwl zzwlVar = zzlsVar.zzh;
            zzyf zzyfVar = zzlsVar.zzi;
            List list = zzlsVar.zzj;
            zzuk zzukVar2 = zzlsVar.zzk;
            boolean z2 = zzlsVar.zzl;
            int i3 = zzlsVar.zzm;
            zzcj zzcjVar = zzlsVar.zzn;
            long j4 = zzlsVar.zzp;
            long j5 = zzlsVar.zzq;
            long j6 = zzlsVar.zzr;
            long j7 = zzlsVar.zzs;
            boolean z3 = zzlsVar.zzo;
            this.zzu = new zzls(zzdaVar, zzukVar, j2, j3, i2, zzitVar, z, zzwlVar, zzyfVar, list, zzukVar2, z2, i3, zzcjVar, j4, j5, j6, j7, false);
        }
    }

    private final void zzY(zzuk zzukVar, zzwl zzwlVar, zzyf zzyfVar) {
        zzda zzdaVar = this.zzu.zza;
        zzxy[] zzxyVarArr = zzyfVar.zzc;
        this.zzf.zze(zzdaVar, zzukVar, this.zza, zzwlVar, zzxyVarArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ac, code lost:
    
        r7 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzZ() throws com.google.android.gms.internal.ads.zzit {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzZ():void");
    }

    private final void zzaa(zzda zzdaVar, zzuk zzukVar, zzda zzdaVar2, zzuk zzukVar2, long j2, boolean z) throws zzit {
        if (!zzai(zzdaVar, zzukVar)) {
            zzcj zzcjVar = zzukVar.zzb() ? zzcj.zza : this.zzu.zzn;
            if (this.zzn.zzc().equals(zzcjVar)) {
                return;
            }
            zzR(zzcjVar);
            zzG(this.zzu.zzn, zzcjVar.zzc, false, false);
            return;
        }
        zzdaVar.zze(zzdaVar.zzn(zzukVar.zza, this.zzl).zzd, this.zzk, 0L);
        zzio zzioVar = this.zzN;
        zzbi zzbiVar = this.zzk.zzl;
        int i2 = zzfs.zza;
        zzioVar.zzd(zzbiVar);
        if (j2 != C7963C.TIME_UNSET) {
            this.zzN.zze(zzr(zzdaVar, zzukVar.zza, j2));
            return;
        }
        if (!zzfs.zzF(!zzdaVar2.zzo() ? zzdaVar2.zze(zzdaVar2.zzn(zzukVar2.zza, this.zzl).zzd, this.zzk, 0L).zzc : null, this.zzk.zzc) || z) {
            this.zzN.zze(C7963C.TIME_UNSET);
        }
    }

    private final void zzab(boolean z, boolean z2) {
        this.zzz = z;
        this.zzA = z2 ? C7963C.TIME_UNSET : SystemClock.elapsedRealtime();
    }

    private final synchronized void zzac(zzfuo zzfuoVar, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + j2;
        boolean z = false;
        while (!Boolean.valueOf(((zzkk) zzfuoVar).zza.zzw).booleanValue() && j2 > 0) {
            try {
                wait(j2);
            } catch (InterruptedException unused) {
                z = true;
            }
            j2 = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final boolean zzad() {
        zzlc zzc = this.zzq.zzc();
        return (zzc == null || zzc.zzd() == Long.MIN_VALUE) ? false : true;
    }

    private static boolean zzae(zzlz zzlzVar) {
        return zzlzVar.zzbd() != 0;
    }

    private final boolean zzaf() {
        zzlc zzd = this.zzq.zzd();
        long j2 = zzd.zzf.zze;
        if (zzd.zzd) {
            return j2 == C7963C.TIME_UNSET || this.zzu.zzr < j2 || !zzah();
        }
        return false;
    }

    private static boolean zzag(zzls zzlsVar, zzcx zzcxVar) {
        zzuk zzukVar = zzlsVar.zzb;
        zzda zzdaVar = zzlsVar.zza;
        return zzdaVar.zzo() || zzdaVar.zzn(zzukVar.zza, zzcxVar).zzg;
    }

    private final boolean zzah() {
        zzls zzlsVar = this.zzu;
        return zzlsVar.zzl && zzlsVar.zzm == 0;
    }

    private final boolean zzai(zzda zzdaVar, zzuk zzukVar) {
        if (!zzukVar.zzb() && !zzdaVar.zzo()) {
            zzdaVar.zze(zzdaVar.zzn(zzukVar.zza, this.zzl).zzd, this.zzk, 0L);
            if (this.zzk.zzb()) {
                zzcz zzczVar = this.zzk;
                if (zzczVar.zzj && zzczVar.zzg != C7963C.TIME_UNSET) {
                    return true;
                }
            }
        }
        return false;
    }

    private static zzam[] zzaj(zzxy zzxyVar) {
        int zzc = zzxyVar != null ? zzxyVar.zzc() : 0;
        zzam[] zzamVarArr = new zzam[zzc];
        for (int i2 = 0; i2 < zzc; i2++) {
            zzamVarArr[i2] = zzxyVar.zzd(i2);
        }
        return zzamVarArr;
    }

    private static final void zzak(zzlv zzlvVar) throws zzit {
        zzlvVar.zzj();
        try {
            zzlvVar.zzc().zzt(zzlvVar.zza(), zzlvVar.zzg());
        } finally {
            zzlvVar.zzh(true);
        }
    }

    private static final void zzal(zzlz zzlzVar) {
        if (zzlzVar.zzbd() == 2) {
            zzlzVar.zzN();
        }
    }

    private static final void zzam(zzlz zzlzVar, long j2) {
        zzlzVar.zzI();
        if (zzlzVar instanceof zzwp) {
            throw null;
        }
    }

    static Object zze(zzcz zzczVar, zzcx zzcxVar, int i2, boolean z, Object obj, zzda zzdaVar, zzda zzdaVar2) {
        int zza = zzdaVar.zza(obj);
        int zzb = zzdaVar.zzb();
        int i3 = 0;
        int i4 = zza;
        int i5 = -1;
        while (true) {
            if (i3 >= zzb || i5 != -1) {
                break;
            }
            i4 = zzdaVar.zzi(i4, zzcxVar, zzczVar, i2, z);
            if (i4 == -1) {
                i5 = -1;
                break;
            }
            i5 = zzdaVar2.zza(zzdaVar.zzf(i4));
            i3++;
        }
        if (i5 == -1) {
            return null;
        }
        return zzdaVar2.zzf(i5);
    }

    static final /* synthetic */ void zzq(zzlv zzlvVar) {
        try {
            zzak(zzlvVar);
        } catch (zzit e2) {
            zzez.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    private final long zzr(zzda zzdaVar, Object obj, long j2) {
        zzdaVar.zze(zzdaVar.zzn(obj, this.zzl).zzd, this.zzk, 0L);
        zzcz zzczVar = this.zzk;
        if (zzczVar.zzg != C7963C.TIME_UNSET && zzczVar.zzb()) {
            zzcz zzczVar2 = this.zzk;
            if (zzczVar2.zzj) {
                long j3 = zzczVar2.zzh;
                return zzfs.zzq((j3 == C7963C.TIME_UNSET ? System.currentTimeMillis() : j3 + SystemClock.elapsedRealtime()) - this.zzk.zzg) - j2;
            }
        }
        return C7963C.TIME_UNSET;
    }

    private final long zzs() {
        return zzt(this.zzu.zzp);
    }

    private final long zzt(long j2) {
        zzlc zzc = this.zzq.zzc();
        if (zzc == null) {
            return 0L;
        }
        return Math.max(0L, j2 - (this.zzH - zzc.zze()));
    }

    private final long zzu(zzuk zzukVar, long j2, boolean z) throws zzit {
        zzlf zzlfVar = this.zzq;
        return zzv(zzukVar, j2, zzlfVar.zzd() != zzlfVar.zze(), z);
    }

    private final long zzv(zzuk zzukVar, long j2, boolean z, boolean z2) throws zzit {
        zzW();
        zzab(false, true);
        if (z2 || this.zzu.zze == 3) {
            zzT(2);
        }
        zzlc zzd = this.zzq.zzd();
        zzlc zzlcVar = zzd;
        while (zzlcVar != null && !zzukVar.equals(zzlcVar.zzf.zza)) {
            zzlcVar = zzlcVar.zzg();
        }
        if (z || zzd != zzlcVar || (zzlcVar != null && zzlcVar.zze() + j2 < 0)) {
            zzlz[] zzlzVarArr = this.zza;
            int length = zzlzVarArr.length;
            for (int i2 = 0; i2 < 2; i2++) {
                zzz(zzlzVarArr[i2]);
            }
            if (zzlcVar != null) {
                while (this.zzq.zzd() != zzlcVar) {
                    this.zzq.zza();
                }
                this.zzq.zzm(zzlcVar);
                zzlcVar.zzp(1000000000000L);
                zzA();
            }
        }
        if (zzlcVar != null) {
            this.zzq.zzm(zzlcVar);
            if (!zzlcVar.zzd) {
                zzlcVar.zzf = zzlcVar.zzf.zzb(j2);
            } else if (zzlcVar.zze) {
                j2 = zzlcVar.zza.zze(j2);
                zzlcVar.zza.zzj(j2 - this.zzm, false);
            }
            zzN(j2);
            zzH();
        } else {
            this.zzq.zzi();
            zzN(j2);
        }
        zzD(false);
        this.zzh.zzi(2);
        return j2;
    }

    private final Pair zzw(zzda zzdaVar) {
        long j2 = 0;
        if (zzdaVar.zzo()) {
            return Pair.create(zzls.zzh(), 0L);
        }
        Pair zzl = zzdaVar.zzl(this.zzk, this.zzl, zzdaVar.zzg(this.zzD), C7963C.TIME_UNSET);
        zzuk zzh = this.zzq.zzh(zzdaVar, zzl.first, 0L);
        long longValue = ((Long) zzl.second).longValue();
        if (zzh.zzb()) {
            zzdaVar.zzn(zzh.zza, this.zzl);
            if (zzh.zzc == this.zzl.zze(zzh.zzb)) {
                this.zzl.zzj();
            }
        } else {
            j2 = longValue;
        }
        return Pair.create(zzh, Long.valueOf(j2));
    }

    private static Pair zzx(zzda zzdaVar, zzks zzksVar, boolean z, int i2, boolean z2, zzcz zzczVar, zzcx zzcxVar) {
        Pair zzl;
        zzda zzdaVar2 = zzksVar.zza;
        if (zzdaVar.zzo()) {
            return null;
        }
        zzda zzdaVar3 = true == zzdaVar2.zzo() ? zzdaVar : zzdaVar2;
        try {
            zzl = zzdaVar3.zzl(zzczVar, zzcxVar, zzksVar.zzb, zzksVar.zzc);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (zzdaVar.equals(zzdaVar3)) {
            return zzl;
        }
        if (zzdaVar.zza(zzl.first) != -1) {
            return (zzdaVar3.zzn(zzl.first, zzcxVar).zzg && zzdaVar3.zze(zzcxVar.zzd, zzczVar, 0L).zzp == zzdaVar3.zza(zzl.first)) ? zzdaVar.zzl(zzczVar, zzcxVar, zzdaVar.zzn(zzl.first, zzcxVar).zzd, zzksVar.zzc) : zzl;
        }
        Object zze = zze(zzczVar, zzcxVar, i2, z2, zzl.first, zzdaVar3, zzdaVar);
        if (zze != null) {
            return zzdaVar.zzl(zzczVar, zzcxVar, zzdaVar.zzn(zze, zzcxVar).zzd, C7963C.TIME_UNSET);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.internal.ads.zzls zzy(com.google.android.gms.internal.ads.zzuk r17, long r18, long r20, long r22, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzy(com.google.android.gms.internal.ads.zzuk, long, long, long, boolean, int):com.google.android.gms.internal.ads.zzls");
    }

    private final void zzz(zzlz zzlzVar) throws zzit {
        if (zzae(zzlzVar)) {
            this.zzn.zzd(zzlzVar);
            zzal(zzlzVar);
            zzlzVar.zzq();
            this.zzF--;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:504:0x0803, code lost:
    
        if (zzaf() != false) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x08a7, code lost:
    
        if (r7 == false) goto L442;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05fa A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0619 A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0665 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0671 A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0693 A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06b1 A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06fe A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x07aa A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0955 A[Catch: RuntimeException -> 0x09c4, IOException -> 0x09ef, zztm -> 0x09f7, zzgr -> 0x09ff, zzcf -> 0x0a07, zzrj -> 0x0a1e, zzit -> 0x0a28, TryCatch #8 {zzcf -> 0x0a07, zzgr -> 0x09ff, zzit -> 0x0a28, zzrj -> 0x0a1e, zztm -> 0x09f7, IOException -> 0x09ef, RuntimeException -> 0x09c4, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:11:0x002e, B:12:0x0033, B:13:0x0038, B:16:0x003f, B:18:0x0048, B:20:0x0056, B:22:0x005e, B:23:0x0069, B:24:0x007d, B:25:0x0095, B:26:0x00b1, B:28:0x00c0, B:29:0x00c4, B:30:0x00d5, B:32:0x00e4, B:33:0x0100, B:34:0x0113, B:35:0x011c, B:37:0x012e, B:38:0x013a, B:39:0x014a, B:41:0x0156, B:44:0x0161, B:45:0x0168, B:46:0x0175, B:49:0x017c, B:51:0x0184, B:53:0x0188, B:55:0x018e, B:57:0x0196, B:59:0x019e, B:61:0x01a1, B:66:0x01a6, B:75:0x01b3, B:77:0x01b4, B:80:0x01bb, B:82:0x01c9, B:83:0x01cc, B:85:0x01d1, B:87:0x01e1, B:88:0x01e4, B:89:0x01e9, B:90:0x01ee, B:92:0x01fa, B:93:0x0206, B:95:0x0212, B:97:0x023e, B:98:0x025e, B:99:0x0263, B:100:0x0267, B:102:0x026c, B:104:0x027d, B:106:0x0289, B:107:0x028c, B:116:0x0297, B:117:0x0298, B:118:0x029d, B:119:0x02a5, B:120:0x02b7, B:122:0x02de, B:130:0x03f5, B:131:0x03c2, B:157:0x03be, B:172:0x0406, B:173:0x0413, B:187:0x0300, B:190:0x0313, B:192:0x0323, B:194:0x033a, B:196:0x0344, B:203:0x0414, B:205:0x0428, B:208:0x0432, B:210:0x0441, B:212:0x044d, B:214:0x047c, B:215:0x0481, B:216:0x0485, B:218:0x0489, B:219:0x0496, B:222:0x05f2, B:224:0x05fa, B:226:0x0602, B:229:0x0607, B:230:0x0613, B:232:0x0619, B:234:0x0621, B:239:0x0631, B:241:0x0637, B:243:0x0657, B:245:0x065d, B:238:0x0662, B:252:0x0667, B:254:0x066b, B:256:0x0671, B:258:0x0675, B:260:0x067d, B:262:0x0683, B:264:0x068d, B:267:0x0693, B:268:0x0696, B:270:0x069f, B:272:0x06b1, B:274:0x06ba, B:276:0x06c2, B:279:0x06cc, B:280:0x06f8, B:282:0x06fe, B:284:0x0704, B:286:0x070b, B:299:0x04a5, B:301:0x04ab, B:304:0x04b1, B:307:0x04bc, B:309:0x04c1, B:312:0x04cf, B:315:0x04d5, B:317:0x04dd, B:321:0x04e0, B:323:0x04e8, B:325:0x04f6, B:327:0x0532, B:329:0x053c, B:332:0x0547, B:334:0x054f, B:336:0x0552, B:339:0x0555, B:341:0x055b, B:343:0x056a, B:345:0x0570, B:347:0x057c, B:349:0x0586, B:351:0x0597, B:355:0x059d, B:354:0x05a8, B:360:0x05ad, B:362:0x05b8, B:365:0x05bd, B:367:0x05c3, B:369:0x05cb, B:371:0x05d1, B:373:0x05d7, B:377:0x05e5, B:378:0x05ec, B:380:0x05ef, B:386:0x0493, B:387:0x0717, B:391:0x0722, B:393:0x072c, B:394:0x0731, B:396:0x073f, B:397:0x0757, B:399:0x075d, B:401:0x0765, B:403:0x076c, B:406:0x0775, B:410:0x0784, B:415:0x0791, B:417:0x0797, B:425:0x07aa, B:428:0x07af, B:436:0x07bb, B:438:0x07c1, B:442:0x07ce, B:444:0x07d6, B:446:0x07da, B:447:0x07e5, B:449:0x07eb, B:450:0x08dd, B:453:0x08e5, B:455:0x08ea, B:457:0x08f2, B:459:0x0900, B:461:0x0907, B:465:0x090b, B:467:0x0911, B:469:0x091a, B:471:0x0920, B:473:0x092b, B:474:0x094f, B:476:0x0955, B:479:0x095e, B:482:0x0980, B:488:0x0971, B:490:0x0975, B:491:0x097b, B:493:0x0932, B:496:0x0940, B:497:0x0947, B:498:0x0948, B:499:0x07f4, B:501:0x07fb, B:503:0x07ff, B:506:0x0885, B:508:0x0891, B:511:0x080c, B:513:0x0810, B:515:0x0824, B:516:0x0832, B:518:0x083e, B:521:0x0847, B:523:0x0851, B:528:0x085c, B:534:0x0895, B:536:0x089c, B:538:0x08a0, B:541:0x08a9, B:543:0x08b9, B:545:0x08c1, B:547:0x08cb, B:549:0x08d0, B:551:0x08d5, B:552:0x08da, B:554:0x07b4, B:555:0x0985, B:558:0x098c, B:560:0x0994, B:563:0x09b2), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0969  */
    /* JADX WARN: Type inference failed for: r2v35, types: [com.google.android.gms.internal.ads.zzhs, com.google.android.gms.internal.ads.zzym] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r38) {
        /*
            Method dump skipped, instructions count: 2828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zziq
    public final void zza(zzcj zzcjVar) {
        this.zzh.zzc(16, zzcjVar).zza();
    }

    public final Looper zzb() {
        return this.zzj;
    }

    final /* synthetic */ Boolean zzd() {
        return Boolean.valueOf(this.zzw);
    }

    @Override // com.google.android.gms.internal.ads.zzwb
    public final /* bridge */ /* synthetic */ void zzf(zzwc zzwcVar) {
        this.zzh.zzc(9, (zzui) zzwcVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final void zzg() {
        this.zzh.zzi(22);
    }

    @Override // com.google.android.gms.internal.ads.zzuh
    public final void zzh(zzui zzuiVar) {
        this.zzh.zzc(8, zzuiVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    public final void zzi() {
        this.zzh.zzi(10);
    }

    public final void zzj() {
        this.zzh.zzb(0).zza();
    }

    public final void zzk(zzda zzdaVar, int i2, long j2) {
        this.zzh.zzc(3, new zzks(zzdaVar, i2, j2)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final synchronized void zzl(zzlv zzlvVar) {
        if (!this.zzw && this.zzj.getThread().isAlive()) {
            this.zzh.zzc(14, zzlvVar).zza();
            return;
        }
        zzez.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        zzlvVar.zzh(false);
    }

    public final void zzm(boolean z, int i2) {
        this.zzh.zzd(1, z ? 1 : 0, i2).zza();
    }

    public final void zzn() {
        this.zzh.zzb(6).zza();
    }

    public final synchronized boolean zzo() {
        if (!this.zzw && this.zzj.getThread().isAlive()) {
            this.zzh.zzi(7);
            zzac(new zzkk(this), this.zzs);
            return this.zzw;
        }
        return true;
    }

    public final void zzp(List list, int i2, long j2, zzwd zzwdVar) {
        this.zzh.zzc(17, new zzko(list, zzwdVar, i2, j2, null)).zza();
    }
}
