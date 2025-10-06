package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzlf {
    private final zzcx zza = new zzcx();
    private final zzcz zzb = new zzcz();
    private final zzmj zzc;
    private final zzeq zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzlc zzh;
    private zzlc zzi;
    private zzlc zzj;
    private int zzk;
    private Object zzl;
    private long zzm;

    public zzlf(zzmj zzmjVar, zzeq zzeqVar) {
        this.zzc = zzmjVar;
        this.zzd = zzeqVar;
    }

    private final boolean zzA(zzda zzdaVar, zzuk zzukVar) {
        if (zzC(zzukVar)) {
            return zzdaVar.zze(zzdaVar.zzn(zzukVar.zza, this.zza).zzd, this.zzb, 0L).zzq == zzdaVar.zza(zzukVar.zza);
        }
        return false;
    }

    private final boolean zzB(zzda zzdaVar) {
        zzlc zzlcVar = this.zzh;
        if (zzlcVar == null) {
            return true;
        }
        int zza = zzdaVar.zza(zzlcVar.zzb);
        while (true) {
            zza = zzdaVar.zzi(zza, this.zza, this.zzb, this.zzf, this.zzg);
            while (true) {
                zzlcVar.getClass();
                if (zzlcVar.zzg() == null || zzlcVar.zzf.zzg) {
                    break;
                }
                zzlcVar = zzlcVar.zzg();
            }
            zzlc zzg = zzlcVar.zzg();
            if (zza == -1 || zzg == null || zzdaVar.zza(zzg.zzb) != zza) {
                break;
            }
            zzlcVar = zzg;
        }
        boolean zzm = zzm(zzlcVar);
        zzlcVar.zzf = zzg(zzdaVar, zzlcVar.zzf);
        return !zzm;
    }

    private static final boolean zzC(zzuk zzukVar) {
        return !zzukVar.zzb() && zzukVar.zze == -1;
    }

    private final long zzs(zzda zzdaVar, Object obj, int i2) {
        zzdaVar.zzn(obj, this.zza);
        this.zza.zzi(i2);
        this.zza.zzk(i2);
        return 0L;
    }

    private final zzld zzt(zzda zzdaVar, zzlc zzlcVar, long j2) {
        long j3;
        zzld zzldVar = zzlcVar.zzf;
        long zze = (zzlcVar.zze() + zzldVar.zze) - j2;
        if (zzldVar.zzg) {
            long j4 = 0;
            int zzi = zzdaVar.zzi(zzdaVar.zza(zzldVar.zza.zza), this.zza, this.zzb, this.zzf, this.zzg);
            if (zzi != -1) {
                int i2 = zzdaVar.zzd(zzi, this.zza, true).zzd;
                Object obj = this.zza.zzc;
                obj.getClass();
                long j5 = zzldVar.zza.zzd;
                if (zzdaVar.zze(i2, this.zzb, 0L).zzp == zzi) {
                    Pair zzm = zzdaVar.zzm(this.zzb, this.zza, i2, C7963C.TIME_UNSET, Math.max(0L, zze));
                    if (zzm != null) {
                        obj = zzm.first;
                        long longValue = ((Long) zzm.second).longValue();
                        zzlc zzg = zzlcVar.zzg();
                        if (zzg == null || !zzg.zzb.equals(obj)) {
                            j5 = this.zze;
                            this.zze = 1 + j5;
                        } else {
                            j5 = zzg.zzf.zza.zzd;
                        }
                        j3 = longValue;
                        j4 = C7963C.TIME_UNSET;
                    }
                } else {
                    j3 = 0;
                }
                zzuk zzx = zzx(zzdaVar, obj, j3, j5, this.zzb, this.zza);
                if (j4 != C7963C.TIME_UNSET && zzldVar.zzc != C7963C.TIME_UNSET) {
                    zzdaVar.zzn(zzldVar.zza.zza, this.zza).zzb();
                    this.zza.zzg();
                }
                return zzu(zzdaVar, zzx, j4, j3);
            }
        } else {
            zzuk zzukVar = zzldVar.zza;
            zzdaVar.zzn(zzukVar.zza, this.zza);
            if (!zzukVar.zzb()) {
                int i3 = zzukVar.zze;
                if (i3 != -1) {
                    this.zza.zzm(i3);
                }
                zzcx zzcxVar = this.zza;
                int i4 = zzukVar.zze;
                int zze2 = zzcxVar.zze(i4);
                zzcxVar.zzn(i4);
                if (zze2 != this.zza.zza(zzukVar.zze)) {
                    return zzv(zzdaVar, zzukVar.zza, zzukVar.zze, zze2, zzldVar.zze, zzukVar.zzd);
                }
                zzs(zzdaVar, zzukVar.zza, zzukVar.zze);
                return zzw(zzdaVar, zzukVar.zza, 0L, zzldVar.zze, zzukVar.zzd);
            }
            int i5 = zzukVar.zzb;
            if (this.zza.zza(i5) != -1) {
                int zzf = this.zza.zzf(i5, zzukVar.zzc);
                if (zzf < 0) {
                    return zzv(zzdaVar, zzukVar.zza, i5, zzf, zzldVar.zzc, zzukVar.zzd);
                }
                long j6 = zzldVar.zzc;
                if (j6 == C7963C.TIME_UNSET) {
                    zzcz zzczVar = this.zzb;
                    zzcx zzcxVar2 = this.zza;
                    Pair zzm2 = zzdaVar.zzm(zzczVar, zzcxVar2, zzcxVar2.zzd, C7963C.TIME_UNSET, Math.max(0L, zze));
                    if (zzm2 != null) {
                        j6 = ((Long) zzm2.second).longValue();
                    }
                }
                zzs(zzdaVar, zzukVar.zza, zzukVar.zzb);
                return zzw(zzdaVar, zzukVar.zza, Math.max(0L, j6), zzldVar.zzc, zzukVar.zzd);
            }
        }
        return null;
    }

    private final zzld zzu(zzda zzdaVar, zzuk zzukVar, long j2, long j3) {
        zzdaVar.zzn(zzukVar.zza, this.zza);
        return zzukVar.zzb() ? zzv(zzdaVar, zzukVar.zza, zzukVar.zzb, zzukVar.zzc, j2, zzukVar.zzd) : zzw(zzdaVar, zzukVar.zza, j3, j2, zzukVar.zzd);
    }

    private final zzld zzv(zzda zzdaVar, Object obj, int i2, int i3, long j2, long j3) {
        zzuk zzukVar = new zzuk(obj, i2, i3, j3);
        Object obj2 = zzukVar.zza;
        long zzh = zzdaVar.zzn(obj2, this.zza).zzh(zzukVar.zzb, zzukVar.zzc);
        if (i3 == this.zza.zze(i2)) {
            this.zza.zzj();
        }
        this.zza.zzn(zzukVar.zzb);
        long j4 = 0;
        if (zzh != C7963C.TIME_UNSET && zzh <= 0) {
            j4 = Math.max(0L, (-1) + zzh);
        }
        return new zzld(zzukVar, j4, j2, C7963C.TIME_UNSET, zzh, false, false, false, false);
    }

    private final zzld zzw(zzda zzdaVar, Object obj, long j2, long j3, long j4) {
        long j5;
        long j6;
        long j7;
        long j8 = j2;
        zzdaVar.zzn(obj, this.zza);
        int zzc = this.zza.zzc(j8);
        if (zzc != -1) {
            this.zza.zzm(zzc);
        }
        if (zzc == -1) {
            this.zza.zzb();
        } else {
            this.zza.zzn(zzc);
        }
        zzuk zzukVar = new zzuk(obj, j4, zzc);
        boolean zzC = zzC(zzukVar);
        boolean zzA = zzA(zzdaVar, zzukVar);
        boolean zzz = zzz(zzdaVar, zzukVar, zzC);
        if (zzc != -1) {
            this.zza.zzn(zzc);
        }
        if (zzc != -1) {
            this.zza.zzi(zzc);
            j5 = 0;
        } else {
            j5 = -9223372036854775807L;
        }
        if (j5 != C7963C.TIME_UNSET) {
            j6 = 0;
            j7 = 0;
        } else {
            j6 = j5;
            j7 = this.zza.zze;
        }
        if (j7 != C7963C.TIME_UNSET && j8 >= j7) {
            j8 = Math.max(0L, j7 - 1);
        }
        return new zzld(zzukVar, j8, j3, j6, j7, false, zzC, zzA, zzz);
    }

    private static zzuk zzx(zzda zzdaVar, Object obj, long j2, long j3, zzcz zzczVar, zzcx zzcxVar) {
        zzdaVar.zzn(obj, zzcxVar);
        zzdaVar.zze(zzcxVar.zzd, zzczVar, 0L);
        zzdaVar.zza(obj);
        zzcxVar.zzb();
        zzdaVar.zzn(obj, zzcxVar);
        int zzd = zzcxVar.zzd(j2);
        return zzd == -1 ? new zzuk(obj, j3, zzcxVar.zzc(j2)) : new zzuk(obj, zzd, zzcxVar.zze(zzd), j3);
    }

    private final void zzy() {
        final zzfwr zzfwrVar = new zzfwr();
        for (zzlc zzlcVar = this.zzh; zzlcVar != null; zzlcVar = zzlcVar.zzg()) {
            zzfwrVar.zzf(zzlcVar.zzf.zza);
        }
        zzlc zzlcVar2 = this.zzi;
        final zzuk zzukVar = zzlcVar2 == null ? null : zzlcVar2.zzf.zza;
        this.zzd.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzle
            @Override // java.lang.Runnable
            public final void run() {
                zzlf.this.zzj(zzfwrVar, zzukVar);
            }
        });
    }

    private final boolean zzz(zzda zzdaVar, zzuk zzukVar, boolean z) {
        int zza = zzdaVar.zza(zzukVar.zza);
        return !zzdaVar.zze(zzdaVar.zzd(zza, this.zza, false).zzd, this.zzb, 0L).zzj && zzdaVar.zzi(zza, this.zza, this.zzb, this.zzf, this.zzg) == -1 && z;
    }

    public final zzlc zza() {
        zzlc zzlcVar = this.zzh;
        if (zzlcVar == null) {
            return null;
        }
        if (zzlcVar == this.zzi) {
            this.zzi = zzlcVar.zzg();
        }
        zzlcVar.zzn();
        int i2 = this.zzk - 1;
        this.zzk = i2;
        if (i2 == 0) {
            this.zzj = null;
            zzlc zzlcVar2 = this.zzh;
            this.zzl = zzlcVar2.zzb;
            this.zzm = zzlcVar2.zzf.zza.zzd;
        }
        this.zzh = this.zzh.zzg();
        zzy();
        return this.zzh;
    }

    public final zzlc zzb() {
        zzlc zzlcVar = this.zzi;
        zzef.zzb(zzlcVar);
        this.zzi = zzlcVar.zzg();
        zzy();
        zzlc zzlcVar2 = this.zzi;
        zzef.zzb(zzlcVar2);
        return zzlcVar2;
    }

    public final zzlc zzc() {
        return this.zzj;
    }

    public final zzlc zzd() {
        return this.zzh;
    }

    public final zzlc zze() {
        return this.zzi;
    }

    public final zzld zzf(long j2, zzls zzlsVar) {
        zzlc zzlcVar = this.zzj;
        return zzlcVar == null ? zzu(zzlsVar.zza, zzlsVar.zzb, zzlsVar.zzc, zzlsVar.zzr) : zzt(zzlsVar.zza, zzlcVar, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.ads.zzld zzg(com.google.android.gms.internal.ads.zzda r19, com.google.android.gms.internal.ads.zzld r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.gms.internal.ads.zzuk r3 = r2.zza
            boolean r12 = zzC(r3)
            boolean r13 = r0.zzA(r1, r3)
            boolean r14 = r0.zzz(r1, r3, r12)
            com.google.android.gms.internal.ads.zzuk r4 = r2.zza
            java.lang.Object r4 = r4.zza
            com.google.android.gms.internal.ads.zzcx r5 = r0.zza
            r1.zzn(r4, r5)
            boolean r1 = r3.zzb()
            r4 = -1
            r5 = 0
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L37
            int r1 = r3.zze
            if (r1 != r4) goto L30
            goto L37
        L30:
            com.google.android.gms.internal.ads.zzcx r9 = r0.zza
            r9.zzi(r1)
            r9 = r5
            goto L38
        L37:
            r9 = r7
        L38:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L4b
            com.google.android.gms.internal.ads.zzcx r1 = r0.zza
            int r5 = r3.zzb
            int r6 = r3.zzc
            long r5 = r1.zzh(r5, r6)
        L48:
            r7 = r9
            r9 = r5
            goto L57
        L4b:
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L52
            r7 = r5
            r9 = r7
            goto L57
        L52:
            com.google.android.gms.internal.ads.zzcx r1 = r0.zza
            long r5 = r1.zze
            goto L48
        L57:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L65
            com.google.android.gms.internal.ads.zzcx r1 = r0.zza
            int r4 = r3.zzb
            r1.zzn(r4)
            goto L6e
        L65:
            int r1 = r3.zze
            if (r1 == r4) goto L6e
            com.google.android.gms.internal.ads.zzcx r4 = r0.zza
            r4.zzn(r1)
        L6e:
            com.google.android.gms.internal.ads.zzld r15 = new com.google.android.gms.internal.ads.zzld
            long r4 = r2.zzb
            long r1 = r2.zzc
            r11 = 0
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlf.zzg(com.google.android.gms.internal.ads.zzda, com.google.android.gms.internal.ads.zzld):com.google.android.gms.internal.ads.zzld");
    }

    public final zzuk zzh(zzda zzdaVar, Object obj, long j2) {
        long j3;
        int zza;
        int i2 = zzdaVar.zzn(obj, this.zza).zzd;
        Object obj2 = this.zzl;
        if (obj2 == null || (zza = zzdaVar.zza(obj2)) == -1 || zzdaVar.zzd(zza, this.zza, false).zzd != i2) {
            zzlc zzlcVar = this.zzh;
            while (true) {
                if (zzlcVar == null) {
                    zzlc zzlcVar2 = this.zzh;
                    while (true) {
                        if (zzlcVar2 != null) {
                            int zza2 = zzdaVar.zza(zzlcVar2.zzb);
                            if (zza2 != -1 && zzdaVar.zzd(zza2, this.zza, false).zzd == i2) {
                                j3 = zzlcVar2.zzf.zza.zzd;
                                break;
                            }
                            zzlcVar2 = zzlcVar2.zzg();
                        } else {
                            j3 = this.zze;
                            this.zze = 1 + j3;
                            if (this.zzh == null) {
                                this.zzl = obj;
                                this.zzm = j3;
                            }
                        }
                    }
                } else {
                    if (zzlcVar.zzb.equals(obj)) {
                        j3 = zzlcVar.zzf.zza.zzd;
                        break;
                    }
                    zzlcVar = zzlcVar.zzg();
                }
            }
        } else {
            j3 = this.zzm;
        }
        long j4 = j3;
        zzdaVar.zzn(obj, this.zza);
        zzdaVar.zze(this.zza.zzd, this.zzb, 0L);
        int zza3 = zzdaVar.zza(obj);
        Object obj3 = obj;
        while (true) {
            zzcz zzczVar = this.zzb;
            if (zza3 < zzczVar.zzp) {
                return zzx(zzdaVar, obj3, j2, j4, zzczVar, this.zza);
            }
            zzdaVar.zzd(zza3, this.zza, true);
            this.zza.zzb();
            zzcx zzcxVar = this.zza;
            if (zzcxVar.zzd(zzcxVar.zze) != -1) {
                obj3 = this.zza.zzc;
                obj3.getClass();
            }
            zza3--;
        }
    }

    public final void zzi() {
        if (this.zzk == 0) {
            return;
        }
        zzlc zzlcVar = this.zzh;
        zzef.zzb(zzlcVar);
        this.zzl = zzlcVar.zzb;
        this.zzm = zzlcVar.zzf.zza.zzd;
        while (zzlcVar != null) {
            zzlcVar.zzn();
            zzlcVar = zzlcVar.zzg();
        }
        this.zzh = null;
        this.zzj = null;
        this.zzi = null;
        this.zzk = 0;
        zzy();
    }

    final /* synthetic */ void zzj(zzfwr zzfwrVar, zzuk zzukVar) {
        this.zzc.zzS(zzfwrVar.zzi(), zzukVar);
    }

    public final void zzk(long j2) {
        zzlc zzlcVar = this.zzj;
        if (zzlcVar != null) {
            zzlcVar.zzm(j2);
        }
    }

    public final boolean zzl(zzui zzuiVar) {
        zzlc zzlcVar = this.zzj;
        return zzlcVar != null && zzlcVar.zza == zzuiVar;
    }

    public final boolean zzm(zzlc zzlcVar) {
        zzef.zzb(zzlcVar);
        boolean z = false;
        if (zzlcVar.equals(this.zzj)) {
            return false;
        }
        this.zzj = zzlcVar;
        while (zzlcVar.zzg() != null) {
            zzlcVar = zzlcVar.zzg();
            zzlcVar.getClass();
            if (zzlcVar == this.zzi) {
                this.zzi = this.zzh;
                z = true;
            }
            zzlcVar.zzn();
            this.zzk--;
        }
        zzlc zzlcVar2 = this.zzj;
        zzlcVar2.getClass();
        zzlcVar2.zzo(null);
        zzy();
        return z;
    }

    public final boolean zzn() {
        zzlc zzlcVar = this.zzj;
        if (zzlcVar != null) {
            return !zzlcVar.zzf.zzi && zzlcVar.zzr() && this.zzj.zzf.zze != C7963C.TIME_UNSET && this.zzk < 100;
        }
        return true;
    }

    public final boolean zzo(zzda zzdaVar, long j2, long j3) {
        zzld zzldVar;
        boolean z;
        zzlc zzlcVar = null;
        for (zzlc zzlcVar2 = this.zzh; zzlcVar2 != null; zzlcVar2 = zzlcVar2.zzg()) {
            zzld zzldVar2 = zzlcVar2.zzf;
            if (zzlcVar == null) {
                zzldVar = zzg(zzdaVar, zzldVar2);
            } else {
                zzld zzt = zzt(zzdaVar, zzlcVar, j2);
                if (zzt == null) {
                    return !zzm(zzlcVar);
                }
                if (zzldVar2.zzb != zzt.zzb || !zzldVar2.zza.equals(zzt.zza)) {
                    return !zzm(zzlcVar);
                }
                zzldVar = zzt;
            }
            zzlcVar2.zzf = zzldVar.zza(zzldVar2.zzc);
            long j4 = zzldVar2.zze;
            long j5 = zzldVar.zze;
            if (j4 != C7963C.TIME_UNSET && j4 != j5) {
                zzlcVar2.zzq();
                long j6 = zzldVar.zze;
                long zze = j6 == C7963C.TIME_UNSET ? Long.MAX_VALUE : j6 + zzlcVar2.zze();
                if (zzlcVar2 == this.zzi) {
                    boolean z2 = zzlcVar2.zzf.zzf;
                    if (j3 == Long.MIN_VALUE || j3 >= zze) {
                        z = true;
                        return zzm(zzlcVar2) && !z;
                    }
                }
                z = false;
                if (zzm(zzlcVar2)) {
                }
            }
            zzlcVar = zzlcVar2;
        }
        return true;
    }

    public final boolean zzp(zzda zzdaVar, int i2) {
        this.zzf = i2;
        return zzB(zzdaVar);
    }

    public final boolean zzq(zzda zzdaVar, boolean z) {
        this.zzg = z;
        return zzB(zzdaVar);
    }

    public final zzlc zzr(zzmb[] zzmbVarArr, zzye zzyeVar, zzyn zzynVar, zzlr zzlrVar, zzld zzldVar, zzyf zzyfVar) {
        zzlc zzlcVar = this.zzj;
        zzlc zzlcVar2 = new zzlc(zzmbVarArr, zzlcVar == null ? 1000000000000L : (zzlcVar.zze() + zzlcVar.zzf.zze) - zzldVar.zzb, zzyeVar, zzynVar, zzlrVar, zzldVar, zzyfVar);
        zzlc zzlcVar3 = this.zzj;
        if (zzlcVar3 != null) {
            zzlcVar3.zzo(zzlcVar2);
        } else {
            this.zzh = zzlcVar2;
            this.zzi = zzlcVar2;
        }
        this.zzl = null;
        this.zzj = zzlcVar2;
        this.zzk++;
        zzy();
        return zzlcVar2;
    }
}
