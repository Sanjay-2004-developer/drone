package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzki extends zzm implements zzjd {
    public static final /* synthetic */ int zzd = 0;
    private final zzmi zzA;
    private final long zzB;
    private int zzC;
    private int zzD;
    private boolean zzE;
    private int zzF;
    private zzmd zzG;
    private zzcn zzH;
    private zzby zzI;
    private zzby zzJ;
    private zzam zzK;
    private zzam zzL;
    private AudioTrack zzM;
    private Object zzN;
    private Surface zzO;
    private int zzP;
    private zzfk zzQ;
    private zzil zzR;
    private zzil zzS;
    private int zzT;
    private zzk zzU;
    private float zzV;
    private boolean zzW;
    private zzee zzX;
    private boolean zzY;
    private boolean zzZ;
    private zzz zzaa;
    private zzdu zzab;
    private zzby zzac;
    private zzls zzad;
    private int zzae;
    private long zzaf;
    private final zzje zzag;
    private zzwd zzah;
    final zzyf zzb;
    final zzcn zzc;
    private final zzei zze;
    private final Context zzf;
    private final zzcr zzg;
    private final zzlz[] zzh;
    private final zzye zzi;
    private final zzeq zzj;
    private final zzkt zzk;
    private final zzew zzl;
    private final CopyOnWriteArraySet zzm;
    private final zzcx zzn;
    private final List zzo;
    private final boolean zzp;
    private final zzuj zzq;
    private final zzmj zzr;
    private final Looper zzs;
    private final zzym zzt;
    private final zzeg zzu;
    private final zzke zzv;
    private final zzkg zzw;
    private final zzif zzx;
    private final zzij zzy;
    private final zzmh zzz;

    static {
        zzbt.zzb("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.gms.internal.ads.zzmj, com.google.android.gms.internal.ads.zzyl, java.lang.Object] */
    public zzki(zzjc zzjcVar, zzcr zzcrVar) {
        Object obj;
        zzei zzeiVar = new zzei(zzeg.zza);
        this.zze = zzeiVar;
        try {
            zzez.zze("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.2.0-beta01] [" + zzfs.zze + C7198a.i.f17669e);
            Context applicationContext = zzjcVar.zza.getApplicationContext();
            this.zzf = applicationContext;
            ?? apply = zzjcVar.zzh.apply(zzjcVar.zzb);
            this.zzr = apply;
            this.zzU = zzjcVar.zzj;
            this.zzP = zzjcVar.zzk;
            this.zzW = false;
            this.zzB = zzjcVar.zzo;
            zzke zzkeVar = new zzke(this, null);
            this.zzv = zzkeVar;
            zzkg zzkgVar = new zzkg(null);
            this.zzw = zzkgVar;
            Handler handler = new Handler(zzjcVar.zzi);
            zzlz[] zza = ((zziv) zzjcVar.zzc).zza.zza(handler, zzkeVar, zzkeVar, zzkeVar, zzkeVar);
            this.zzh = zza;
            int length = zza.length;
            zzye zzyeVar = (zzye) zzjcVar.zze.zza();
            this.zzi = zzyeVar;
            this.zzq = zzjc.zza(((zziw) zzjcVar.zzd).zza);
            zzyq zzg = zzyq.zzg(((zziz) zzjcVar.zzg).zza);
            this.zzt = zzg;
            this.zzp = zzjcVar.zzl;
            this.zzG = zzjcVar.zzm;
            Looper looper = zzjcVar.zzi;
            this.zzs = looper;
            zzeg zzegVar = zzjcVar.zzb;
            this.zzu = zzegVar;
            this.zzg = zzcrVar;
            zzew zzewVar = new zzew(looper, zzegVar, new zzeu() { // from class: com.google.android.gms.internal.ads.zzjy
                @Override // com.google.android.gms.internal.ads.zzeu
                public final void zza(Object obj2, zzah zzahVar) {
                }
            });
            this.zzl = zzewVar;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzm = copyOnWriteArraySet;
            this.zzo = new ArrayList();
            this.zzah = new zzwd(0);
            int length2 = zza.length;
            zzyf zzyfVar = new zzyf(new zzmc[2], new zzxy[2], zzdn.zza, null);
            this.zzb = zzyfVar;
            this.zzn = new zzcx();
            zzcl zzclVar = new zzcl();
            zzclVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzyeVar.zzm();
            zzclVar.zzd(29, true);
            zzclVar.zzd(23, false);
            zzclVar.zzd(25, false);
            zzclVar.zzd(33, false);
            zzclVar.zzd(26, false);
            zzclVar.zzd(34, false);
            zzcn zze = zzclVar.zze();
            this.zzc = zze;
            zzcl zzclVar2 = new zzcl();
            zzclVar2.zzb(zze);
            zzclVar2.zza(4);
            zzclVar2.zza(10);
            this.zzH = zzclVar2.zze();
            this.zzj = zzegVar.zzb(looper, null);
            zzje zzjeVar = new zzje(this);
            this.zzag = zzjeVar;
            this.zzad = zzls.zzg(zzyfVar);
            apply.zzR(zzcrVar, looper);
            this.zzk = new zzkt(zza, zzyeVar, zzyfVar, (zzkw) zzjcVar.zzf.zza(), zzg, 0, false, apply, this.zzG, zzjcVar.zzr, zzjcVar.zzn, false, looper, zzegVar, zzjeVar, zzfs.zza < 31 ? new zzov() : zzjz.zza(applicationContext, this, zzjcVar.zzp), null);
            this.zzV = 1.0f;
            this.zzI = zzby.zza;
            zzby zzbyVar = zzby.zza;
            this.zzJ = zzbyVar;
            this.zzac = zzbyVar;
            this.zzae = -1;
            if (zzfs.zza >= 21) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.zzT = audioManager == null ? -1 : audioManager.generateAudioSessionId();
                obj = null;
            } else {
                AudioTrack audioTrack = this.zzM;
                if (audioTrack == null || audioTrack.getAudioSessionId() == 0) {
                    obj = null;
                } else {
                    this.zzM.release();
                    obj = null;
                    this.zzM = null;
                }
                if (this.zzM == null) {
                    this.zzM = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.zzT = this.zzM.getAudioSessionId();
            }
            this.zzX = zzee.zza;
            this.zzY = true;
            apply.getClass();
            zzewVar.zzb(apply);
            zzg.zze(new Handler(looper), apply);
            copyOnWriteArraySet.add(zzkeVar);
            this.zzx = new zzif(zzjcVar.zza, handler, zzkeVar);
            this.zzy = new zzij(zzjcVar.zza, handler, zzkeVar);
            zzfs.zzF(obj, obj);
            this.zzz = new zzmh(zzjcVar.zza);
            this.zzA = new zzmi(zzjcVar.zza);
            this.zzaa = new zzx(0).zza();
            this.zzab = zzdu.zza;
            this.zzQ = zzfk.zza;
            zzyeVar.zzj(this.zzU);
            zzag(1, 10, Integer.valueOf(this.zzT));
            zzag(2, 10, Integer.valueOf(this.zzT));
            zzag(1, 3, this.zzU);
            zzag(2, 4, Integer.valueOf(this.zzP));
            zzag(2, 5, 0);
            zzag(1, 9, Boolean.valueOf(this.zzW));
            zzag(2, 7, zzkgVar);
            zzag(6, 8, zzkgVar);
            zzeiVar.zze();
        } catch (Throwable th) {
            this.zze.zze();
            throw th;
        }
    }

    static /* bridge */ /* synthetic */ void zzP(zzki zzkiVar, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzkiVar.zzai(surface);
        zzkiVar.zzO = surface;
    }

    private final int zzW(zzls zzlsVar) {
        return zzlsVar.zza.zzo() ? this.zzae : zzlsVar.zza.zzn(zzlsVar.zzb.zza, this.zzn).zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzX(boolean z, int i2) {
        return (!z || i2 == 1) ? 1 : 2;
    }

    private final long zzY(zzls zzlsVar) {
        if (!zzlsVar.zzb.zzb()) {
            return zzfs.zzt(zzZ(zzlsVar));
        }
        zzlsVar.zza.zzn(zzlsVar.zzb.zza, this.zzn);
        if (zzlsVar.zzc == C7963C.TIME_UNSET) {
            long j2 = zzlsVar.zza.zze(zzW(zzlsVar), this.zza, 0L).zzn;
            return zzfs.zzt(0L);
        }
        int i2 = zzfs.zza;
        return zzfs.zzt(zzlsVar.zzc) + zzfs.zzt(0L);
    }

    private final long zzZ(zzls zzlsVar) {
        if (zzlsVar.zza.zzo()) {
            return zzfs.zzq(this.zzaf);
        }
        boolean z = zzlsVar.zzo;
        long j2 = zzlsVar.zzr;
        if (zzlsVar.zzb.zzb()) {
            return j2;
        }
        zzab(zzlsVar.zza, zzlsVar.zzb, j2);
        return j2;
    }

    private static long zzaa(zzls zzlsVar) {
        zzcz zzczVar = new zzcz();
        zzcx zzcxVar = new zzcx();
        zzlsVar.zza.zzn(zzlsVar.zzb.zza, zzcxVar);
        long j2 = zzlsVar.zzc;
        if (j2 != C7963C.TIME_UNSET) {
            return j2;
        }
        long j3 = zzlsVar.zza.zze(zzcxVar.zzd, zzczVar, 0L).zzn;
        return 0L;
    }

    private final long zzab(zzda zzdaVar, zzuk zzukVar, long j2) {
        zzdaVar.zzn(zzukVar.zza, this.zzn);
        return j2;
    }

    private final Pair zzac(zzda zzdaVar, int i2, long j2) {
        if (zzdaVar.zzo()) {
            this.zzae = i2;
            if (j2 == C7963C.TIME_UNSET) {
                j2 = 0;
            }
            this.zzaf = j2;
            return null;
        }
        if (i2 == -1 || i2 >= zzdaVar.zzc()) {
            i2 = zzdaVar.zzg(false);
            long j3 = zzdaVar.zze(i2, this.zza, 0L).zzn;
            j2 = zzfs.zzt(0L);
        }
        return zzdaVar.zzl(this.zza, this.zzn, i2, zzfs.zzq(j2));
    }

    private final zzls zzad(zzls zzlsVar, zzda zzdaVar, Pair pair) {
        zzef.zzd(zzdaVar.zzo() || pair != null);
        zzda zzdaVar2 = zzlsVar.zza;
        long zzY = zzY(zzlsVar);
        zzls zzf = zzlsVar.zzf(zzdaVar);
        if (zzdaVar.zzo()) {
            zzuk zzh = zzls.zzh();
            long zzq = zzfs.zzq(this.zzaf);
            zzls zza = zzf.zzb(zzh, zzq, zzq, zzq, 0L, zzwl.zza, this.zzb, zzfwu.zzl()).zza(zzh);
            zza.zzp = zza.zzr;
            return zza;
        }
        Object obj = zzf.zzb.zza;
        int i2 = zzfs.zza;
        boolean z = !obj.equals(pair.first);
        zzuk zzukVar = z ? new zzuk(pair.first, -1L) : zzf.zzb;
        long longValue = ((Long) pair.second).longValue();
        long zzq2 = zzfs.zzq(zzY);
        if (!zzdaVar2.zzo()) {
            zzdaVar2.zzn(obj, this.zzn);
        }
        if (z || longValue < zzq2) {
            zzef.zzf(!zzukVar.zzb());
            zzls zza2 = zzf.zzb(zzukVar, longValue, longValue, longValue, 0L, z ? zzwl.zza : zzf.zzh, z ? this.zzb : zzf.zzi, z ? zzfwu.zzl() : zzf.zzj).zza(zzukVar);
            zza2.zzp = longValue;
            return zza2;
        }
        if (longValue != zzq2) {
            zzef.zzf(!zzukVar.zzb());
            long max = Math.max(0L, zzf.zzq - (longValue - zzq2));
            long j2 = zzf.zzp;
            if (zzf.zzk.equals(zzf.zzb)) {
                j2 = longValue + max;
            }
            zzls zzb = zzf.zzb(zzukVar, longValue, longValue, longValue, max, zzf.zzh, zzf.zzi, zzf.zzj);
            zzb.zzp = j2;
            return zzb;
        }
        int zza3 = zzdaVar.zza(zzf.zzk.zza);
        if (zza3 != -1 && zzdaVar.zzd(zza3, this.zzn, false).zzd == zzdaVar.zzn(zzukVar.zza, this.zzn).zzd) {
            return zzf;
        }
        zzdaVar.zzn(zzukVar.zza, this.zzn);
        long zzh2 = zzukVar.zzb() ? this.zzn.zzh(zzukVar.zzb, zzukVar.zzc) : this.zzn.zze;
        zzls zza4 = zzf.zzb(zzukVar, zzf.zzr, zzf.zzr, zzf.zzd, zzh2 - zzf.zzr, zzf.zzh, zzf.zzi, zzf.zzj).zza(zzukVar);
        zza4.zzp = zzh2;
        return zza4;
    }

    private final zzlv zzae(zzlu zzluVar) {
        int zzW = zzW(this.zzad);
        zzda zzdaVar = this.zzad.zza;
        int i2 = zzW == -1 ? 0 : zzW;
        zzeg zzegVar = this.zzu;
        zzkt zzktVar = this.zzk;
        return new zzlv(zzktVar, zzluVar, zzdaVar, i2, zzegVar, zzktVar.zzb());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaf(final int i2, final int i3) {
        if (i2 == this.zzQ.zzb() && i3 == this.zzQ.zza()) {
            return;
        }
        this.zzQ = new zzfk(i2, i3);
        zzew zzewVar = this.zzl;
        zzewVar.zzd(24, new zzet() { // from class: com.google.android.gms.internal.ads.zzjv
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                int i4 = zzki.zzd;
                ((zzco) obj).zzo(i2, i3);
            }
        });
        zzewVar.zzc();
        zzag(2, 14, new zzfk(i2, i3));
    }

    private final void zzag(int i2, int i3, Object obj) {
        zzlz[] zzlzVarArr = this.zzh;
        int length = zzlzVarArr.length;
        for (int i4 = 0; i4 < 2; i4++) {
            zzlz zzlzVar = zzlzVarArr[i4];
            if (zzlzVar.zzb() == i2) {
                zzlv zzae = zzae(zzlzVar);
                zzae.zzf(i3);
                zzae.zze(obj);
                zzae.zzd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzah() {
        zzag(1, 2, Float.valueOf(this.zzV * this.zzy.zza()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzai(Object obj) {
        ArrayList arrayList = new ArrayList();
        zzlz[] zzlzVarArr = this.zzh;
        int length = zzlzVarArr.length;
        boolean z = false;
        for (int i2 = 0; i2 < 2; i2++) {
            zzlz zzlzVar = zzlzVarArr[i2];
            if (zzlzVar.zzb() == 2) {
                zzlv zzae = zzae(zzlzVar);
                zzae.zzf(1);
                zzae.zze(obj);
                zzae.zzd();
                arrayList.add(zzae);
            }
        }
        Object obj2 = this.zzN;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((zzlv) it.next()).zzi(this.zzB);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj3 = this.zzN;
            Surface surface = this.zzO;
            if (obj3 == surface) {
                surface.release();
                this.zzO = null;
            }
        }
        this.zzN = obj;
        if (z) {
            zzaj(zzit.zzd(new zzku(3), 1003));
        }
    }

    private final void zzaj(zzit zzitVar) {
        zzls zzlsVar = this.zzad;
        zzls zza = zzlsVar.zza(zzlsVar.zzb);
        zza.zzp = zza.zzr;
        zza.zzq = 0L;
        zzls zze = zza.zze(1);
        if (zzitVar != null) {
            zze = zze.zzd(zzitVar);
        }
        this.zzC++;
        this.zzk.zzn();
        zzal(zze, 0, 1, false, 5, C7963C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzak(boolean z, int i2, int i3) {
        int i4 = 0;
        boolean z2 = z && i2 != -1;
        if (z2 && i2 != 1) {
            i4 = 1;
        }
        zzls zzlsVar = this.zzad;
        if (zzlsVar.zzl == z2 && zzlsVar.zzm == i4) {
            return;
        }
        this.zzC++;
        boolean z3 = zzlsVar.zzo;
        zzls zzc = zzlsVar.zzc(z2, i4);
        this.zzk.zzm(z2, i4);
        zzal(zzc, 0, i3, false, 5, C7963C.TIME_UNSET, -1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0475 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x047f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x048a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x049b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ec  */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzal(final com.google.android.gms.internal.ads.zzls r44, final int r45, final int r46, boolean r47, int r48, long r49, int r51, boolean r52) {
        /*
            Method dump skipped, instructions count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzki.zzal(com.google.android.gms.internal.ads.zzls, int, int, boolean, int, long, int, boolean):void");
    }

    private final void zzam() {
        int zzf = zzf();
        if (zzf == 2 || zzf == 3) {
            zzan();
            boolean z = this.zzad.zzo;
            zzv();
            zzv();
        }
    }

    private final void zzan() {
        this.zze.zzb();
        if (Thread.currentThread() != this.zzs.getThread()) {
            String format = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.zzs.getThread().getName());
            if (this.zzY) {
                throw new IllegalStateException(format);
            }
            zzez.zzg("ExoPlayerImpl", format, this.zzZ ? null : new IllegalStateException());
            this.zzZ = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzjd
    public final void zzA(zzmm zzmmVar) {
        zzan();
        this.zzr.zzQ(zzmmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzjd
    public final void zzB(zzum zzumVar) {
        zzan();
        List singletonList = Collections.singletonList(zzumVar);
        zzan();
        zzan();
        zzW(this.zzad);
        zzk();
        this.zzC++;
        if (!this.zzo.isEmpty()) {
            int size = this.zzo.size();
            for (int i2 = size - 1; i2 >= 0; i2--) {
                this.zzo.remove(i2);
            }
            this.zzah = this.zzah.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < singletonList.size(); i3++) {
            zzlp zzlpVar = new zzlp((zzum) singletonList.get(i3), this.zzp);
            arrayList.add(zzlpVar);
            this.zzo.add(i3, new zzkh(zzlpVar.zzb, zzlpVar.zza));
        }
        this.zzah = this.zzah.zzg(0, arrayList.size());
        zzlx zzlxVar = new zzlx(this.zzo, this.zzah);
        if (!zzlxVar.zzo() && zzlxVar.zzc() < 0) {
            throw new zzaq(zzlxVar, -1, C7963C.TIME_UNSET);
        }
        int zzg = zzlxVar.zzg(false);
        zzls zzad = zzad(this.zzad, zzlxVar, zzac(zzlxVar, zzg, C7963C.TIME_UNSET));
        int i4 = zzad.zze;
        if (zzg != -1 && i4 != 1) {
            i4 = 4;
            if (!zzlxVar.zzo() && zzg < zzlxVar.zzc()) {
                i4 = 2;
            }
        }
        zzls zze = zzad.zze(i4);
        this.zzk.zzp(arrayList, zzg, zzfs.zzq(C7963C.TIME_UNSET), this.zzah);
        zzal(zze, 0, 1, (this.zzad.zzb.zza.equals(zze.zzb.zza) || this.zzad.zza.zzo()) ? false : true, 4, zzZ(zze), -1, false);
    }

    public final zzit zzE() {
        zzan();
        return this.zzad.zzf;
    }

    final /* synthetic */ void zzS(zzkr zzkrVar) {
        long j2;
        boolean z;
        int i2 = this.zzC - zzkrVar.zzb;
        this.zzC = i2;
        boolean z2 = true;
        if (zzkrVar.zzc) {
            this.zzD = zzkrVar.zzd;
            this.zzE = true;
        }
        if (zzkrVar.zze) {
            this.zzF = zzkrVar.zzf;
        }
        if (i2 == 0) {
            zzda zzdaVar = zzkrVar.zza.zza;
            if (!this.zzad.zza.zzo() && zzdaVar.zzo()) {
                this.zzae = -1;
                this.zzaf = 0L;
            }
            if (!zzdaVar.zzo()) {
                List zzw = ((zzlx) zzdaVar).zzw();
                zzef.zzf(zzw.size() == this.zzo.size());
                for (int i3 = 0; i3 < zzw.size(); i3++) {
                    ((zzkh) this.zzo.get(i3)).zzc((zzda) zzw.get(i3));
                }
            }
            if (this.zzE) {
                if (zzkrVar.zza.zzb.equals(this.zzad.zzb) && zzkrVar.zza.zzd == this.zzad.zzr) {
                    z2 = false;
                }
                if (!z2) {
                    j2 = -9223372036854775807L;
                } else if (zzdaVar.zzo() || zzkrVar.zza.zzb.zzb()) {
                    j2 = zzkrVar.zza.zzd;
                } else {
                    zzls zzlsVar = zzkrVar.zza;
                    zzuk zzukVar = zzlsVar.zzb;
                    j2 = zzlsVar.zzd;
                    zzab(zzdaVar, zzukVar, j2);
                }
                z = z2;
            } else {
                j2 = -9223372036854775807L;
                z = false;
            }
            this.zzE = false;
            zzal(zzkrVar.zza, 1, this.zzF, z, this.zzD, j2, -1, false);
        }
    }

    final /* synthetic */ void zzT(final zzkr zzkrVar) {
        this.zzj.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzjx
            @Override // java.lang.Runnable
            public final void run() {
                zzki.this.zzS(zzkrVar);
            }
        });
    }

    final /* synthetic */ void zzU(zzco zzcoVar) {
        zzcoVar.zza(this.zzH);
    }

    @Override // com.google.android.gms.internal.ads.zzm
    public final void zza(int i2, long j2, int i3, boolean z) {
        zzan();
        zzef.zzd(i2 >= 0);
        this.zzr.zzu();
        zzda zzdaVar = this.zzad.zza;
        if (zzdaVar.zzo() || i2 < zzdaVar.zzc()) {
            this.zzC++;
            if (zzx()) {
                zzez.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzkr zzkrVar = new zzkr(this.zzad);
                zzkrVar.zza(1);
                this.zzag.zza.zzT(zzkrVar);
                return;
            }
            zzls zzlsVar = this.zzad;
            int i4 = zzlsVar.zze;
            if (i4 == 3 || (i4 == 4 && !zzdaVar.zzo())) {
                zzlsVar = this.zzad.zze(2);
            }
            int zzd2 = zzd();
            zzls zzad = zzad(zzlsVar, zzdaVar, zzac(zzdaVar, i2, j2));
            this.zzk.zzk(zzdaVar, i2, zzfs.zzq(j2));
            zzal(zzad, 0, 1, true, 1, zzZ(zzad), zzd2, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzb() {
        zzan();
        if (zzx()) {
            return this.zzad.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzc() {
        zzan();
        if (zzx()) {
            return this.zzad.zzb.zzc;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzd() {
        zzan();
        int zzW = zzW(this.zzad);
        if (zzW == -1) {
            return 0;
        }
        return zzW;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zze() {
        zzan();
        if (this.zzad.zza.zzo()) {
            return 0;
        }
        zzls zzlsVar = this.zzad;
        return zzlsVar.zza.zza(zzlsVar.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzf() {
        zzan();
        return this.zzad.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzg() {
        zzan();
        return this.zzad.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzh() {
        zzan();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final long zzi() {
        zzan();
        if (zzx()) {
            zzls zzlsVar = this.zzad;
            return zzlsVar.zzk.equals(zzlsVar.zzb) ? zzfs.zzt(this.zzad.zzp) : zzl();
        }
        zzan();
        if (this.zzad.zza.zzo()) {
            return this.zzaf;
        }
        zzls zzlsVar2 = this.zzad;
        long j2 = 0;
        if (zzlsVar2.zzk.zzd != zzlsVar2.zzb.zzd) {
            return zzfs.zzt(zzlsVar2.zza.zze(zzd(), this.zza, 0L).zzo);
        }
        long j3 = zzlsVar2.zzp;
        if (this.zzad.zzk.zzb()) {
            zzls zzlsVar3 = this.zzad;
            zzlsVar3.zza.zzn(zzlsVar3.zzk.zza, this.zzn).zzi(this.zzad.zzk.zzb);
        } else {
            j2 = j3;
        }
        zzls zzlsVar4 = this.zzad;
        zzab(zzlsVar4.zza, zzlsVar4.zzk, j2);
        return zzfs.zzt(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final long zzj() {
        zzan();
        return zzY(this.zzad);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final long zzk() {
        zzan();
        return zzfs.zzt(zzZ(this.zzad));
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final long zzl() {
        zzan();
        if (!zzx()) {
            zzda zzn = zzn();
            return zzn.zzo() ? C7963C.TIME_UNSET : zzfs.zzt(zzn.zze(zzd(), this.zza, 0L).zzo);
        }
        zzls zzlsVar = this.zzad;
        zzuk zzukVar = zzlsVar.zzb;
        zzlsVar.zza.zzn(zzukVar.zza, this.zzn);
        return zzfs.zzt(this.zzn.zzh(zzukVar.zzb, zzukVar.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final long zzm() {
        zzan();
        return zzfs.zzt(this.zzad.zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final zzda zzn() {
        zzan();
        return this.zzad.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final zzdn zzo() {
        zzan();
        return this.zzad.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzp() {
        zzan();
        zzij zzijVar = this.zzy;
        boolean zzv = zzv();
        int zzb = zzijVar.zzb(zzv, 2);
        zzak(zzv, zzb, zzX(zzv, zzb));
        zzls zzlsVar = this.zzad;
        if (zzlsVar.zze != 1) {
            return;
        }
        zzls zzd2 = zzlsVar.zzd(null);
        zzls zze = zzd2.zze(true == zzd2.zza.zzo() ? 4 : 2);
        this.zzC++;
        this.zzk.zzj();
        zzal(zze, 1, 1, false, 5, C7963C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzq() {
        AudioTrack audioTrack;
        zzez.zze("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.2.0-beta01] [" + zzfs.zze + "] [" + zzbt.zza() + C7198a.i.f17669e);
        zzan();
        if (zzfs.zza < 21 && (audioTrack = this.zzM) != null) {
            audioTrack.release();
            this.zzM = null;
        }
        this.zzy.zzd();
        if (!this.zzk.zzo()) {
            zzew zzewVar = this.zzl;
            zzewVar.zzd(10, new zzet() { // from class: com.google.android.gms.internal.ads.zzjw
                @Override // com.google.android.gms.internal.ads.zzet
                public final void zza(Object obj) {
                    ((zzco) obj).zzj(zzit.zzd(new zzku(1), 1003));
                }
            });
            zzewVar.zzc();
        }
        this.zzl.zze();
        this.zzj.zze(null);
        this.zzt.zzf(this.zzr);
        boolean z = this.zzad.zzo;
        zzls zze = this.zzad.zze(1);
        this.zzad = zze;
        zzls zza = zze.zza(zze.zzb);
        this.zzad = zza;
        zza.zzp = zza.zzr;
        this.zzad.zzq = 0L;
        this.zzr.zzP();
        this.zzi.zzi();
        Surface surface = this.zzO;
        if (surface != null) {
            surface.release();
            this.zzO = null;
        }
        this.zzX = zzee.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzr(boolean z) {
        zzan();
        int zzb = this.zzy.zzb(z, zzf());
        zzak(z, zzb, zzX(z, zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzs(Surface surface) {
        zzan();
        zzai(surface);
        int i2 = surface == null ? 0 : -1;
        zzaf(i2, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzt(float f2) {
        zzan();
        final float max = Math.max(0.0f, Math.min(f2, 1.0f));
        if (this.zzV == max) {
            return;
        }
        this.zzV = max;
        zzah();
        zzew zzewVar = this.zzl;
        zzewVar.zzd(22, new zzet() { // from class: com.google.android.gms.internal.ads.zzjm
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                int i2 = zzki.zzd;
                ((zzco) obj).zzs(max);
            }
        });
        zzewVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzu() {
        zzan();
        this.zzy.zzb(zzv(), 1);
        zzaj(null);
        this.zzX = new zzee(zzfwu.zzl(), this.zzad.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final boolean zzv() {
        zzan();
        return this.zzad.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final boolean zzw() {
        zzan();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final boolean zzx() {
        zzan();
        return this.zzad.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzjd
    public final int zzy() {
        zzan();
        int length = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzjd
    public final void zzz(zzmm zzmmVar) {
        this.zzr.zzt(zzmmVar);
    }
}
