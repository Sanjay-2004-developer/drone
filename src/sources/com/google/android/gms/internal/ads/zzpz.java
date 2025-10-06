package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.lang.reflect.Method;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzpz {
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private boolean zzE;
    private long zzF;
    private long zzG;
    private boolean zzH;
    private long zzI;
    private zzeg zzJ;
    private final zzpy zza;
    private final long[] zzb;
    private AudioTrack zzc;
    private int zzd;
    private int zze;
    private zzpx zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private float zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private Method zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private long zzv;
    private int zzw;
    private int zzx;
    private long zzy;
    private long zzz;

    public zzpz(zzpy zzpyVar) {
        this.zza = zzpyVar;
        int i2 = zzfs.zza;
        try {
            this.zzn = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzb = new long[10];
        this.zzJ = zzeg.zza;
    }

    private final long zzm() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = 2;
        if (this.zzy != C7963C.TIME_UNSET) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2) {
                return this.zzA;
            }
            return Math.min(this.zzB, this.zzA + zzfs.zzn(zzfs.zzo(zzfs.zzq(elapsedRealtime) - this.zzy, this.zzj), this.zzg));
        }
        if (elapsedRealtime - this.zzs >= 5) {
            AudioTrack audioTrack2 = this.zzc;
            audioTrack2.getClass();
            int playState = audioTrack2.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack2.getPlaybackHeadPosition() & 4294967295L;
                long j2 = 0;
                if (this.zzh) {
                    if (playState != 2) {
                        i2 = playState;
                    } else if (playbackHeadPosition == 0) {
                        this.zzv = this.zzt;
                    }
                    playbackHeadPosition += this.zzv;
                    playState = i2;
                }
                if (zzfs.zza <= 29) {
                    if (playbackHeadPosition != 0) {
                        j2 = playbackHeadPosition;
                    } else if (this.zzt > 0 && playState == 3) {
                        if (this.zzz == C7963C.TIME_UNSET) {
                            this.zzz = elapsedRealtime;
                        }
                    }
                    this.zzz = C7963C.TIME_UNSET;
                    playbackHeadPosition = j2;
                }
                if (this.zzt > playbackHeadPosition) {
                    this.zzu++;
                }
                this.zzt = playbackHeadPosition;
            }
            this.zzs = elapsedRealtime;
        }
        return this.zzt + this.zzI + (this.zzu << 32);
    }

    private final long zzn() {
        return zzfs.zzr(zzm(), this.zzg);
    }

    private final void zzo() {
        this.zzl = 0L;
        this.zzx = 0;
        this.zzw = 0;
        this.zzm = 0L;
        this.zzD = 0L;
        this.zzG = 0L;
        this.zzk = false;
    }

    public final int zza(long j2) {
        return this.zze - ((int) (j2 - (zzm() * this.zzd)));
    }

    public final long zzb(boolean z) {
        long zzn;
        zzps zzpsVar;
        zzps zzpsVar2;
        zzpn zzpnVar;
        String str;
        long zzH;
        long zzI;
        long zzH2;
        long zzI2;
        Method method;
        zzpz zzpzVar = this;
        AudioTrack audioTrack = zzpzVar.zzc;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - zzpzVar.zzm >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                long zzn2 = zzn();
                if (zzn2 != 0) {
                    zzpzVar.zzb[zzpzVar.zzw] = zzfs.zzp(zzn2, zzpzVar.zzj) - nanoTime;
                    zzpzVar.zzw = (zzpzVar.zzw + 1) % 10;
                    int i2 = zzpzVar.zzx;
                    if (i2 < 10) {
                        zzpzVar.zzx = i2 + 1;
                    }
                    zzpzVar.zzm = nanoTime;
                    zzpzVar.zzl = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = zzpzVar.zzx;
                        if (i3 >= i4) {
                            break;
                        }
                        zzpzVar.zzl += zzpzVar.zzb[i3] / i4;
                        i3++;
                    }
                }
            }
            if (!zzpzVar.zzh) {
                zzpx zzpxVar = zzpzVar.zzf;
                zzpxVar.getClass();
                if (zzpxVar.zzg(nanoTime)) {
                    long zzb = zzpxVar.zzb();
                    long zza = zzpxVar.zza();
                    str = "DefaultAudioSink";
                    long zzn3 = zzn();
                    if (Math.abs(zzb - nanoTime) > 5000000) {
                        zzqw zzqwVar = ((zzqr) zzpzVar.zza).zza;
                        zzH2 = zzqwVar.zzH();
                        zzI2 = zzqwVar.zzI();
                        zzez.zzf(str, "Spurious audio timestamp (system clock mismatch): " + zza + ", " + zzb + ", " + nanoTime + ", " + zzn3 + ", " + zzH2 + ", " + zzI2);
                        zzpxVar.zzd();
                    } else if (Math.abs(zzfs.zzr(zza, zzpzVar.zzg) - zzn3) > 5000000) {
                        zzqw zzqwVar2 = ((zzqr) zzpzVar.zza).zza;
                        zzH = zzqwVar2.zzH();
                        zzI = zzqwVar2.zzI();
                        zzez.zzf(str, "Spurious audio timestamp (frame position mismatch): " + zza + ", " + zzb + ", " + nanoTime + ", " + zzn3 + ", " + zzH + ", " + zzI);
                        zzpxVar.zzd();
                    } else {
                        zzpxVar.zzc();
                    }
                    zzpzVar = this;
                } else {
                    str = "DefaultAudioSink";
                }
                if (zzpzVar.zzq && (method = zzpzVar.zzn) != null && nanoTime - zzpzVar.zzr >= 500000) {
                    try {
                        AudioTrack audioTrack2 = zzpzVar.zzc;
                        audioTrack2.getClass();
                        Integer num = (Integer) method.invoke(audioTrack2, new Object[0]);
                        int i5 = zzfs.zza;
                        long intValue = (num.intValue() * 1000) - zzpzVar.zzi;
                        zzpzVar.zzo = intValue;
                        long max = Math.max(intValue, 0L);
                        zzpzVar.zzo = max;
                        if (max > 5000000) {
                            zzez.zzf(str, "Ignoring impossibly large audio latency: " + max);
                            zzpzVar.zzo = 0L;
                        }
                    } catch (Exception unused) {
                        zzpzVar.zzn = null;
                    }
                    zzpzVar.zzr = nanoTime;
                }
            }
        }
        long nanoTime2 = System.nanoTime() / 1000;
        zzpx zzpxVar2 = zzpzVar.zzf;
        zzpxVar2.getClass();
        boolean zzf = zzpxVar2.zzf();
        if (zzf) {
            zzn = zzfs.zzr(zzpxVar2.zza(), zzpzVar.zzg) + zzfs.zzo(nanoTime2 - zzpxVar2.zzb(), zzpzVar.zzj);
        } else {
            zzn = zzpzVar.zzx == 0 ? zzn() : zzfs.zzo(zzpzVar.zzl + nanoTime2, zzpzVar.zzj);
            if (!z) {
                zzn = Math.max(0L, zzn - zzpzVar.zzo);
            }
        }
        if (zzpzVar.zzE != zzf) {
            zzpzVar.zzG = zzpzVar.zzD;
            zzpzVar.zzF = zzpzVar.zzC;
        }
        long j2 = nanoTime2 - zzpzVar.zzG;
        if (j2 < 1000000) {
            long zzo = zzpzVar.zzF + zzfs.zzo(j2, zzpzVar.zzj);
            long j3 = (j2 * 1000) / 1000000;
            zzn = ((zzn * j3) + ((1000 - j3) * zzo)) / 1000;
        }
        if (!zzpzVar.zzk) {
            long j4 = zzpzVar.zzC;
            if (zzn > j4) {
                zzpzVar.zzk = true;
                int i6 = zzfs.zza;
                long currentTimeMillis = System.currentTimeMillis() - zzfs.zzt(zzfs.zzp(zzfs.zzt(zzn - j4), zzpzVar.zzj));
                zzqw zzqwVar3 = ((zzqr) zzpzVar.zza).zza;
                zzpsVar = zzqwVar3.zzp;
                if (zzpsVar != null) {
                    zzpsVar2 = zzqwVar3.zzp;
                    zzpnVar = ((zzrb) zzpsVar2).zza.zzc;
                    zzpnVar.zzv(currentTimeMillis);
                }
            }
        }
        zzpzVar.zzD = nanoTime2;
        zzpzVar.zzC = zzn;
        zzpzVar.zzE = zzf;
        return zzn;
    }

    public final void zzc(long j2) {
        this.zzA = zzm();
        this.zzy = zzfs.zzq(SystemClock.elapsedRealtime());
        this.zzB = j2;
    }

    public final void zzd() {
        zzo();
        this.zzc = null;
        this.zzf = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zze(android.media.AudioTrack r3, boolean r4, int r5, int r6, int r7) {
        /*
            r2 = this;
            r2.zzc = r3
            r2.zzd = r6
            r2.zze = r7
            com.google.android.gms.internal.ads.zzpx r0 = new com.google.android.gms.internal.ads.zzpx
            r0.<init>(r3)
            r2.zzf = r0
            int r3 = r3.getSampleRate()
            r2.zzg = r3
            r3 = 0
            if (r4 == 0) goto L25
            int r4 = com.google.android.gms.internal.ads.zzfs.zza
            r0 = 23
            if (r4 >= r0) goto L25
            r4 = 5
            r0 = 1
            if (r5 == r4) goto L26
            r4 = 6
            if (r5 != r4) goto L25
            r5 = 6
            goto L26
        L25:
            r0 = 0
        L26:
            r2.zzh = r0
            boolean r4 = com.google.android.gms.internal.ads.zzfs.zzG(r5)
            r2.zzq = r4
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L3e
            int r7 = r7 / r6
            long r4 = (long) r7
            int r6 = r2.zzg
            long r4 = com.google.android.gms.internal.ads.zzfs.zzr(r4, r6)
            goto L3f
        L3e:
            r4 = r0
        L3f:
            r2.zzi = r4
            r4 = 0
            r2.zzt = r4
            r2.zzu = r4
            r2.zzH = r3
            r2.zzI = r4
            r2.zzv = r4
            r2.zzp = r3
            r2.zzy = r0
            r2.zzz = r0
            r2.zzr = r4
            r2.zzo = r4
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.zzj = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpz.zze(android.media.AudioTrack, boolean, int, int, int):void");
    }

    public final void zzf(zzeg zzegVar) {
        this.zzJ = zzegVar;
    }

    public final void zzg() {
        if (this.zzy != C7963C.TIME_UNSET) {
            this.zzy = zzfs.zzq(SystemClock.elapsedRealtime());
        }
        zzpx zzpxVar = this.zzf;
        zzpxVar.getClass();
        zzpxVar.zze();
    }

    public final boolean zzh(long j2) {
        if (j2 > zzfs.zzn(zzb(false), this.zzg)) {
            return true;
        }
        if (this.zzh) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2 && zzm() == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzi() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzj(long j2) {
        return this.zzz != C7963C.TIME_UNSET && j2 > 0 && SystemClock.elapsedRealtime() - this.zzz >= 200;
    }

    public final boolean zzk(long j2) {
        zzps zzpsVar;
        long j3;
        zzps zzpsVar2;
        zzpn zzpnVar;
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        if (this.zzh) {
            if (playState == 2) {
                this.zzp = false;
                return false;
            }
            if (playState == 1) {
                if (zzm() == 0) {
                    return false;
                }
                playState = 1;
            }
        }
        boolean z = this.zzp;
        boolean zzh = zzh(j2);
        this.zzp = zzh;
        if (z && !zzh && playState != 1) {
            zzpy zzpyVar = this.zza;
            int i2 = this.zze;
            long zzt = zzfs.zzt(this.zzi);
            zzqr zzqrVar = (zzqr) zzpyVar;
            zzqw zzqwVar = zzqrVar.zza;
            zzpsVar = zzqwVar.zzp;
            if (zzpsVar != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                j3 = zzqwVar.zzV;
                zzpsVar2 = zzqrVar.zza.zzp;
                zzpnVar = ((zzrb) zzpsVar2).zza.zzc;
                zzpnVar.zzx(i2, zzt, elapsedRealtime - j3);
            }
        }
        return true;
    }

    public final boolean zzl() {
        zzo();
        if (this.zzy != C7963C.TIME_UNSET) {
            this.zzA = zzm();
            return false;
        }
        zzpx zzpxVar = this.zzf;
        zzpxVar.getClass();
        zzpxVar.zze();
        return true;
    }
}
