package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.SparseArray;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.objectweb.asm.Opcodes;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzahd implements zzace {
    public static final zzacl zza = new zzacl() { // from class: com.google.android.gms.internal.ads.zzagz
        @Override // com.google.android.gms.internal.ads.zzacl
        public final /* synthetic */ zzace[] zza(Uri uri, Map map) {
            int i2 = zzack.zza;
            zzacl zzaclVar = zzahd.zza;
            return new zzace[]{new zzahd(0)};
        }
    };
    private static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final byte[] zze;
    private static final UUID zzf;
    private static final Map zzg;
    private long zzA;
    private zzahc zzB;
    private boolean zzC;
    private int zzD;
    private long zzE;
    private boolean zzF;
    private long zzG;
    private long zzH;
    private long zzI;
    private zzfa zzJ;
    private zzfa zzK;
    private boolean zzL;
    private boolean zzM;
    private int zzN;
    private long zzO;
    private long zzP;
    private int zzQ;
    private int zzR;
    private int[] zzS;
    private int zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private boolean zzX;
    private long zzY;
    private int zzZ;
    private int zzaa;
    private int zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private int zzaf;
    private byte zzag;
    private boolean zzah;
    private zzach zzai;
    private final zzagy zzh;
    private final zzahf zzi;
    private final SparseArray zzj;
    private final boolean zzk;
    private final zzfj zzl;
    private final zzfj zzm;
    private final zzfj zzn;
    private final zzfj zzo;
    private final zzfj zzp;
    private final zzfj zzq;
    private final zzfj zzr;
    private final zzfj zzs;
    private final zzfj zzt;
    private final zzfj zzu;
    private ByteBuffer zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        int i2 = zzfs.zza;
        zzc = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(zzftl.zzc);
        zzd = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zze = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zzf = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", Integer.valueOf(Opcodes.GETFIELD));
        hashMap.put("htc_video_rotA-270", Integer.valueOf(VerticalSeekBar.ROTATION_ANGLE_CW_270));
        zzg = Collections.unmodifiableMap(hashMap);
    }

    public zzahd() {
        this(0);
    }

    @RequiresNonNull({"#2.output"})
    private final int zzn(zzacf zzacfVar, zzahc zzahcVar, int i2, boolean z) throws IOException {
        int i3;
        if ("S_TEXT/UTF8".equals(zzahcVar.zzb)) {
            zzv(zzacfVar, zzb, i2);
            int i4 = this.zzaa;
            zzu();
            return i4;
        }
        if ("S_TEXT/ASS".equals(zzahcVar.zzb)) {
            zzv(zzacfVar, zzd, i2);
            int i5 = this.zzaa;
            zzu();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(zzahcVar.zzb)) {
            zzv(zzacfVar, zze, i2);
            int i6 = this.zzaa;
            zzu();
            return i6;
        }
        zzadk zzadkVar = zzahcVar.zzW;
        if (!this.zzac) {
            if (zzahcVar.zzg) {
                this.zzV &= -1073741825;
                if (!this.zzad) {
                    ((zzabu) zzacfVar).zzn(this.zzn.zzI(), 0, 1, false);
                    this.zzZ++;
                    if ((this.zzn.zzI()[0] & 128) == 128) {
                        throw zzcf.zza("Extension bit is set in signal byte", null);
                    }
                    this.zzag = this.zzn.zzI()[0];
                    this.zzad = true;
                }
                byte b2 = this.zzag;
                if ((b2 & 1) == 1) {
                    int i7 = b2 & 2;
                    this.zzV |= 1073741824;
                    if (!this.zzah) {
                        ((zzabu) zzacfVar).zzn(this.zzs.zzI(), 0, 8, false);
                        this.zzZ += 8;
                        this.zzah = true;
                        this.zzn.zzI()[0] = (byte) ((i7 != 2 ? 0 : 128) | 8);
                        this.zzn.zzG(0);
                        zzadkVar.zzs(this.zzn, 1, 1);
                        this.zzaa++;
                        this.zzs.zzG(0);
                        zzadkVar.zzs(this.zzs, 8, 1);
                        this.zzaa += 8;
                    }
                    if (i7 == 2) {
                        if (!this.zzae) {
                            ((zzabu) zzacfVar).zzn(this.zzn.zzI(), 0, 1, false);
                            this.zzZ++;
                            this.zzn.zzG(0);
                            this.zzaf = this.zzn.zzl();
                            this.zzae = true;
                        }
                        int i8 = this.zzaf * 4;
                        this.zzn.zzD(i8);
                        ((zzabu) zzacfVar).zzn(this.zzn.zzI(), 0, i8, false);
                        this.zzZ += i8;
                        int i9 = (this.zzaf >> 1) + 1;
                        int i10 = (i9 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzv;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.zzv = ByteBuffer.allocate(i10);
                        }
                        this.zzv.position(0);
                        this.zzv.putShort((short) i9);
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            i3 = this.zzaf;
                            if (i11 >= i3) {
                                break;
                            }
                            int zzo = this.zzn.zzo();
                            int i13 = zzo - i12;
                            if (i11 % 2 == 0) {
                                this.zzv.putShort((short) i13);
                            } else {
                                this.zzv.putInt(i13);
                            }
                            i11++;
                            i12 = zzo;
                        }
                        int i14 = (i2 - this.zzZ) - i12;
                        if ((i3 & 1) == 1) {
                            this.zzv.putInt(i14);
                        } else {
                            this.zzv.putShort((short) i14);
                            this.zzv.putInt(0);
                        }
                        this.zzt.zzE(this.zzv.array(), i10);
                        zzadkVar.zzs(this.zzt, i10, 1);
                        this.zzaa += i10;
                    }
                }
            } else {
                byte[] bArr = zzahcVar.zzh;
                if (bArr != null) {
                    this.zzq.zzE(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(zzahcVar.zzb) ? zzahcVar.zzf > 0 : z) {
                this.zzV |= 268435456;
                this.zzu.zzD(0);
                int zzd2 = (this.zzq.zzd() + i2) - this.zzZ;
                this.zzn.zzD(4);
                this.zzn.zzI()[0] = (byte) ((zzd2 >> 24) & 255);
                this.zzn.zzI()[1] = (byte) ((zzd2 >> 16) & 255);
                this.zzn.zzI()[2] = (byte) ((zzd2 >> 8) & 255);
                this.zzn.zzI()[3] = (byte) (zzd2 & 255);
                zzadkVar.zzs(this.zzn, 4, 2);
                this.zzaa += 4;
            }
            this.zzac = true;
        }
        int zzd3 = i2 + this.zzq.zzd();
        if (!"V_MPEG4/ISO/AVC".equals(zzahcVar.zzb) && !"V_MPEGH/ISO/HEVC".equals(zzahcVar.zzb)) {
            if (zzahcVar.zzT != null) {
                zzef.zzf(this.zzq.zzd() == 0);
                zzahcVar.zzT.zzd(zzacfVar);
            }
            while (true) {
                int i15 = this.zzZ;
                if (i15 >= zzd3) {
                    break;
                }
                int zzo2 = zzo(zzacfVar, zzadkVar, zzd3 - i15);
                this.zzZ += zzo2;
                this.zzaa += zzo2;
            }
        } else {
            byte[] zzI = this.zzm.zzI();
            zzI[0] = 0;
            zzI[1] = 0;
            zzI[2] = 0;
            int i16 = zzahcVar.zzX;
            int i17 = 4 - i16;
            while (this.zzZ < zzd3) {
                int i18 = this.zzab;
                if (i18 == 0) {
                    int min = Math.min(i16, this.zzq.zza());
                    ((zzabu) zzacfVar).zzn(zzI, i17 + min, i16 - min, false);
                    if (min > 0) {
                        this.zzq.zzC(zzI, i17, min);
                    }
                    this.zzZ += i16;
                    this.zzm.zzG(0);
                    this.zzab = this.zzm.zzo();
                    this.zzl.zzG(0);
                    zzadi.zzb(zzadkVar, this.zzl, 4);
                    this.zzaa += 4;
                } else {
                    int zzo3 = zzo(zzacfVar, zzadkVar, i18);
                    this.zzZ += zzo3;
                    this.zzaa += zzo3;
                    this.zzab -= zzo3;
                }
            }
        }
        if ("A_VORBIS".equals(zzahcVar.zzb)) {
            this.zzo.zzG(0);
            zzadi.zzb(zzadkVar, this.zzo, 4);
            this.zzaa += 4;
        }
        int i19 = this.zzaa;
        zzu();
        return i19;
    }

    private final int zzo(zzacf zzacfVar, zzadk zzadkVar, int i2) throws IOException {
        int zza2 = this.zzq.zza();
        if (zza2 <= 0) {
            return zzadi.zza(zzadkVar, zzacfVar, i2, false);
        }
        int min = Math.min(i2, zza2);
        zzadi.zzb(zzadkVar, this.zzq, min);
        return min;
    }

    private final long zzp(long j2) throws zzcf {
        long j3 = this.zzy;
        if (j3 != C7963C.TIME_UNSET) {
            return zzfs.zzs(j2, j3, 1000L, RoundingMode.FLOOR);
        }
        throw zzcf.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private final void zzq(int i2) throws zzcf {
        if (this.zzJ == null || this.zzK == null) {
            throw zzcf.zza("Element " + i2 + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private final void zzr(int i2) throws zzcf {
        if (this.zzB != null) {
            return;
        }
        throw zzcf.zza("Element " + i2 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0 A[EDGE_INSN: B:50:0x00e0->B:49:0x00e0 BREAK  A[LOOP:0: B:42:0x00c5->B:46:0x00dd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"#1.output"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzs(com.google.android.gms.internal.ads.zzahc r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahd.zzs(com.google.android.gms.internal.ads.zzahc, long, int, int, int):void");
    }

    private final void zzt(zzacf zzacfVar, int i2) throws IOException {
        if (this.zzn.zzd() >= i2) {
            return;
        }
        if (this.zzn.zzb() < i2) {
            zzfj zzfjVar = this.zzn;
            int zzb2 = zzfjVar.zzb();
            zzfjVar.zzA(Math.max(zzb2 + zzb2, i2));
        }
        zzfj zzfjVar2 = this.zzn;
        ((zzabu) zzacfVar).zzn(zzfjVar2.zzI(), zzfjVar2.zzd(), i2 - zzfjVar2.zzd(), false);
        this.zzn.zzF(i2);
    }

    private final void zzu() {
        this.zzZ = 0;
        this.zzaa = 0;
        this.zzab = 0;
        this.zzac = false;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = 0;
        this.zzag = (byte) 0;
        this.zzah = false;
        this.zzq.zzD(0);
    }

    private final void zzv(zzacf zzacfVar, byte[] bArr, int i2) throws IOException {
        int length = bArr.length;
        int i3 = length + i2;
        if (this.zzr.zzb() < i3) {
            zzfj zzfjVar = this.zzr;
            byte[] copyOf = Arrays.copyOf(bArr, i3 + i2);
            zzfjVar.zzE(copyOf, copyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.zzr.zzI(), 0, length);
        }
        ((zzabu) zzacfVar).zzn(this.zzr.zzI(), length, i2, false);
        this.zzr.zzG(0);
        this.zzr.zzF(i3);
    }

    private static byte[] zzw(long j2, String str, long j3) {
        zzef.zzd(j2 != C7963C.TIME_UNSET);
        int i2 = (int) (j2 / 3600000000L);
        long j4 = j2 - (i2 * 3600000000L);
        int i3 = (int) (j4 / 60000000);
        long j5 = j4 - (i3 * 60000000);
        int i4 = (int) (j5 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j5 - (i4 * 1000000)) / j3)));
        int i5 = zzfs.zza;
        return format.getBytes(zzftl.zzc);
    }

    private static int[] zzx(int[] iArr, int i2) {
        if (iArr == null) {
            return new int[i2];
        }
        int length = iArr.length;
        return length >= i2 ? iArr : new int[Math.max(length + length, i2)];
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final int zzb(zzacf zzacfVar, zzadb zzadbVar) throws IOException {
        this.zzM = false;
        while (!this.zzM) {
            if (!this.zzh.zzc(zzacfVar)) {
                for (int i2 = 0; i2 < this.zzj.size(); i2++) {
                    zzahc zzahcVar = (zzahc) this.zzj.valueAt(i2);
                    zzahcVar.zzW.getClass();
                    zzadl zzadlVar = zzahcVar.zzT;
                    if (zzadlVar != null) {
                        zzadlVar.zza(zzahcVar.zzW, zzahcVar.zzi);
                    }
                }
                return -1;
            }
            long zzf2 = zzacfVar.zzf();
            if (this.zzF) {
                this.zzH = zzf2;
                zzadbVar.zza = this.zzG;
                this.zzF = false;
                return 1;
            }
            if (this.zzC) {
                long j2 = this.zzH;
                if (j2 != -1) {
                    zzadbVar.zza = j2;
                    this.zzH = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzc(zzach zzachVar) {
        this.zzai = zzachVar;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzd(long j2, long j3) {
        this.zzI = C7963C.TIME_UNSET;
        this.zzN = 0;
        this.zzh.zzb();
        this.zzi.zze();
        zzu();
        for (int i2 = 0; i2 < this.zzj.size(); i2++) {
            zzadl zzadlVar = ((zzahc) this.zzj.valueAt(i2)).zzT;
            if (zzadlVar != null) {
                zzadlVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final boolean zze(zzacf zzacfVar) throws IOException {
        return new zzahe().zza(zzacfVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01e6, code lost:
    
        if (r5.equals("V_MPEGH/ISO/HEVC") != false) goto L188;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void zzh(int r22) throws com.google.android.gms.internal.ads.zzcf {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahd.zzh(int):void");
    }

    protected final void zzk(int i2, long j2, long j3) throws zzcf {
        zzef.zzb(this.zzai);
        if (i2 == 160) {
            this.zzX = false;
            this.zzY = 0L;
            return;
        }
        if (i2 == 174) {
            this.zzB = new zzahc();
            return;
        }
        if (i2 == 187) {
            this.zzL = false;
            return;
        }
        if (i2 == 19899) {
            this.zzD = -1;
            this.zzE = -1L;
            return;
        }
        if (i2 == 20533) {
            zzr(i2);
            this.zzB.zzg = true;
            return;
        }
        if (i2 == 21968) {
            zzr(i2);
            this.zzB.zzx = true;
            return;
        }
        if (i2 == 408125543) {
            long j4 = this.zzx;
            if (j4 != -1 && j4 != j2) {
                throw zzcf.zza("Multiple Segment elements not supported", null);
            }
            this.zzx = j2;
            this.zzw = j3;
            return;
        }
        if (i2 == 475249515) {
            this.zzJ = new zzfa(32);
            this.zzK = new zzfa(32);
        } else if (i2 == 524531317 && !this.zzC) {
            if (this.zzk && this.zzG != -1) {
                this.zzF = true;
            } else {
                this.zzai.zzO(new zzadd(this.zzA, 0L));
                this.zzC = true;
            }
        }
    }

    public zzahd(int i2) {
        zzagw zzagwVar = new zzagw();
        this.zzx = -1L;
        this.zzy = C7963C.TIME_UNSET;
        this.zzz = C7963C.TIME_UNSET;
        this.zzA = C7963C.TIME_UNSET;
        this.zzG = -1L;
        this.zzH = -1L;
        this.zzI = C7963C.TIME_UNSET;
        this.zzh = zzagwVar;
        zzagwVar.zza(new zzahb(this, null));
        this.zzk = true;
        this.zzi = new zzahf();
        this.zzj = new SparseArray();
        this.zzn = new zzfj(4);
        this.zzo = new zzfj(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzp = new zzfj(4);
        this.zzl = new zzfj(zzgg.zza);
        this.zzm = new zzfj(4);
        this.zzq = new zzfj();
        this.zzr = new zzfj();
        this.zzs = new zzfj(8);
        this.zzt = new zzfj();
        this.zzu = new zzfj();
        this.zzS = new int[1];
    }

    protected final void zzl(int i2, String str) throws zzcf {
        if (i2 == 134) {
            zzr(i2);
            this.zzB.zzb = str;
            return;
        }
        if (i2 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            throw zzcf.zza("DocType " + str + " not supported", null);
        }
        if (i2 == 21358) {
            zzr(i2);
            this.zzB.zza = str;
        } else {
            if (i2 != 2274716) {
                return;
            }
            zzr(i2);
            this.zzB.zzZ = str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0284, code lost:
    
        throw com.google.android.gms.internal.ads.zzcf.zza("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void zzg(int r20, int r21, com.google.android.gms.internal.ads.zzacf r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahd.zzg(int, int, com.google.android.gms.internal.ads.zzacf):void");
    }

    protected final void zzj(int i2, long j2) throws zzcf {
        boolean z;
        if (i2 == 20529) {
            if (j2 == 0) {
                return;
            }
            throw zzcf.zza("ContentEncodingOrder " + j2 + " not supported", null);
        }
        if (i2 == 20530) {
            if (j2 == 1) {
                return;
            }
            throw zzcf.zza("ContentEncodingScope " + j2 + " not supported", null);
        }
        switch (i2) {
            case 131:
                zzr(i2);
                this.zzB.zzd = (int) j2;
                return;
            case 136:
                z = j2 == 1;
                zzr(i2);
                this.zzB.zzV = z;
                return;
            case 155:
                this.zzP = zzp(j2);
                return;
            case Opcodes.IF_ICMPEQ /* 159 */:
                zzr(i2);
                this.zzB.zzO = (int) j2;
                return;
            case Opcodes.ARETURN /* 176 */:
                zzr(i2);
                this.zzB.zzl = (int) j2;
                return;
            case Opcodes.PUTSTATIC /* 179 */:
                zzq(i2);
                this.zzJ.zzc(zzp(j2));
                return;
            case Opcodes.INVOKEDYNAMIC /* 186 */:
                zzr(i2);
                this.zzB.zzm = (int) j2;
                return;
            case 215:
                zzr(i2);
                this.zzB.zzc = (int) j2;
                return;
            case 231:
                this.zzI = zzp(j2);
                return;
            case 238:
                this.zzW = (int) j2;
                return;
            case 241:
                if (this.zzL) {
                    return;
                }
                zzq(i2);
                this.zzK.zzc(j2);
                this.zzL = true;
                return;
            case 251:
                this.zzX = true;
                return;
            case 16871:
                zzr(i2);
                this.zzB.zzY = (int) j2;
                return;
            case 16980:
                if (j2 == 3) {
                    return;
                }
                throw zzcf.zza("ContentCompAlgo " + j2 + " not supported", null);
            case 17029:
                if (j2 < 1 || j2 > 2) {
                    throw zzcf.zza("DocTypeReadVersion " + j2 + " not supported", null);
                }
                return;
            case 17143:
                if (j2 == 1) {
                    return;
                }
                throw zzcf.zza("EBMLReadVersion " + j2 + " not supported", null);
            case 18401:
                if (j2 == 5) {
                    return;
                }
                throw zzcf.zza("ContentEncAlgo " + j2 + " not supported", null);
            case 18408:
                if (j2 == 1) {
                    return;
                }
                throw zzcf.zza("AESSettingsCipherMode " + j2 + " not supported", null);
            case 21420:
                this.zzE = j2 + this.zzx;
                return;
            case 21432:
                int i3 = (int) j2;
                zzr(i2);
                if (i3 == 0) {
                    this.zzB.zzw = 0;
                    return;
                }
                if (i3 == 1) {
                    this.zzB.zzw = 2;
                    return;
                } else if (i3 == 3) {
                    this.zzB.zzw = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.zzB.zzw = 3;
                    return;
                }
            case 21680:
                zzr(i2);
                this.zzB.zzo = (int) j2;
                return;
            case 21682:
                zzr(i2);
                this.zzB.zzq = (int) j2;
                return;
            case 21690:
                zzr(i2);
                this.zzB.zzp = (int) j2;
                return;
            case 21930:
                z = j2 == 1;
                zzr(i2);
                this.zzB.zzU = z;
                return;
            case 21938:
                zzr(i2);
                zzahc zzahcVar = this.zzB;
                zzahcVar.zzx = true;
                zzahcVar.zzn = (int) j2;
                return;
            case 21998:
                zzr(i2);
                this.zzB.zzf = (int) j2;
                return;
            case 22186:
                zzr(i2);
                this.zzB.zzR = j2;
                return;
            case 22203:
                zzr(i2);
                this.zzB.zzS = j2;
                return;
            case 25188:
                zzr(i2);
                this.zzB.zzP = (int) j2;
                return;
            case 30114:
                this.zzY = j2;
                return;
            case 30321:
                int i4 = (int) j2;
                zzr(i2);
                if (i4 == 0) {
                    this.zzB.zzr = 0;
                    return;
                }
                if (i4 == 1) {
                    this.zzB.zzr = 1;
                    return;
                } else if (i4 == 2) {
                    this.zzB.zzr = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.zzB.zzr = 3;
                    return;
                }
            case 2352003:
                zzr(i2);
                this.zzB.zze = (int) j2;
                return;
            case 2807729:
                this.zzy = j2;
                return;
            default:
                switch (i2) {
                    case 21945:
                        int i5 = (int) j2;
                        zzr(i2);
                        if (i5 == 1) {
                            this.zzB.zzA = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.zzB.zzA = 1;
                            return;
                        }
                    case 21946:
                        zzr(i2);
                        int zzb2 = zzs.zzb((int) j2);
                        if (zzb2 != -1) {
                            this.zzB.zzz = zzb2;
                            return;
                        }
                        return;
                    case 21947:
                        zzr(i2);
                        this.zzB.zzx = true;
                        int zza2 = zzs.zza((int) j2);
                        if (zza2 != -1) {
                            this.zzB.zzy = zza2;
                            return;
                        }
                        return;
                    case 21948:
                        zzr(i2);
                        this.zzB.zzB = (int) j2;
                        return;
                    case 21949:
                        zzr(i2);
                        this.zzB.zzC = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    protected final void zzi(int i2, double d2) throws zzcf {
        if (i2 == 181) {
            zzr(i2);
            this.zzB.zzQ = (int) d2;
            return;
        }
        if (i2 == 17545) {
            this.zzz = (long) d2;
            return;
        }
        switch (i2) {
            case 21969:
                zzr(i2);
                this.zzB.zzD = (float) d2;
                break;
            case 21970:
                zzr(i2);
                this.zzB.zzE = (float) d2;
                break;
            case 21971:
                zzr(i2);
                this.zzB.zzF = (float) d2;
                break;
            case 21972:
                zzr(i2);
                this.zzB.zzG = (float) d2;
                break;
            case 21973:
                zzr(i2);
                this.zzB.zzH = (float) d2;
                break;
            case 21974:
                zzr(i2);
                this.zzB.zzI = (float) d2;
                break;
            case 21975:
                zzr(i2);
                this.zzB.zzJ = (float) d2;
                break;
            case 21976:
                zzr(i2);
                this.zzB.zzK = (float) d2;
                break;
            case 21977:
                zzr(i2);
                this.zzB.zzL = (float) d2;
                break;
            case 21978:
                zzr(i2);
                this.zzB.zzM = (float) d2;
                break;
            default:
                switch (i2) {
                    case 30323:
                        zzr(i2);
                        this.zzB.zzs = (float) d2;
                        break;
                    case 30324:
                        zzr(i2);
                        this.zzB.zzt = (float) d2;
                        break;
                    case 30325:
                        zzr(i2);
                        this.zzB.zzu = (float) d2;
                        break;
                }
        }
    }
}
