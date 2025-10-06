package com.facebook.ads.redexgen.p284X;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.facebook.ads.redexgen.X.XL */
/* loaded from: assets/audience_network.dex */
public final class C5320XL implements InterfaceC3941AW {
    public static boolean A0p;
    public static boolean A0q;
    public static byte[] A0r;
    public static String[] A0s = {"hUCCDXcY4t01difYD4QJmSlSRe7RVS9F", "yHOnf8lHgEM0FI0EKX1KbB3TaozNa", "kXByBOPR65DToxooqsu0gGt9HKAYl4Vo", "NIkyagP1AzDGImvyfrRhWneTEqqmK", "aXPRHAu0VDe5efXXlwPVbrYy41", "xYrm6yKJij65q9D2CisZETvgfz", "Fi2DTXQipqprJDEroL63LN5SWS4FAMqA", "8o6UBOAn3xAy4ZEKn0SjK2UR42QgxF0P"};
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public AudioTrack A0M;
    public AudioTrack A0N;
    public C38889f A0O;
    public C38889f A0P;
    public C3920AB A0Q;
    public InterfaceC3939AU A0R;
    public ByteBuffer A0S;
    public ByteBuffer A0T;
    public ByteBuffer A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public byte[] A0c;
    public InterfaceC3928AJ[] A0d;
    public ByteBuffer[] A0e;
    public final ConditionVariable A0f;
    public final C3921AC A0g;
    public final C3947Ac A0h;
    public final C5323XO A0i;
    public final InterfaceC3950Af A0j;
    public final C5314XF A0k;
    public final ArrayDeque<C3952Ah> A0l;
    public final boolean A0m;
    public final InterfaceC3928AJ[] A0n;
    public final InterfaceC3928AJ[] A0o;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private AudioTrack A0F(int i2) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i2);
    }

    public static String A0I(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0r, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 10);
        }
        return new String(copyOfRange);
    }

    public static void A0O() {
        A0r = new byte[]{33, 45, 106, 98, 121, 45, 82, 102, 119, 122, 124, 71, 97, 114, 112, 120, 47, 2, 24, 8, 4, 5, 31, 2, 5, 30, 2, 31, 18, 75, 15, 14, 31, 14, 8, 31, 14, 15, 75, 48, 14, 19, 27, 14, 8, 31, 14, 15, 75, 33, 57, 38, 43, 38, 46, 78, 121, 111, 121, 104, 104, 117, 114, 123, 60, 111, 104, 125, 112, 112, 121, 120, 60, 125, 105, 120, 117, 115, 60, 104, 110, 125, Byte.MAX_VALUE, 119, 46, 21, 30, 3, 11, 30, 24, 15, 30, 31, 91, 26, 14, 31, 18, 20, 91, 30, 21, 24, 20, 31, 18, 21, 28, 65, 91, 58, 1, 28, 26, 31, 31, 0, 29, 27, 10, 11, 79, 12, 7, 14, 1, 1, 10, 3, 79, 12, 0, 26, 1, 27, 85, 79, 24, 121, 112, 108, 107, 122, 109, 41, 58, 40, 58};
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0201, code lost:
    
        if (r4 != 6) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x020a, code lost:
    
        if (r4 != 7) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x020c, code lost:
    
        r9.A02 = 49152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0213, code lost:
    
        r9.A02 = 294912;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0203, code lost:
    
        r9.A02 = com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink.DEFAULT_BUFFER_SIZE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01d3, code lost:
    
        if (r6 != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0145, code lost:
    
        if (r8 == r12) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0149, code lost:
    
        if (r9.A07 != r5) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0158, code lost:
    
        if (r8 == r12) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0192, code lost:
    
        if (r6 != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0194, code lost:
    
        r3 = android.media.AudioTrack.getMinBufferSize(r12, r5, r9.A08);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019b, code lost:
    
        if (r3 == (-2)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x019d, code lost:
    
        com.facebook.ads.redexgen.p284X.C4336HI.A04(r4);
        r9.A02 = com.facebook.ads.redexgen.p284X.C4377Hx.A06(r3 * 4, ((int) A07(250000)) * r9.A09, (int) java.lang.Math.max(r3, A07(750000) * r9.A09));
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c5, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d6, code lost:
    
        r4 = r9.A08;
        r3 = com.facebook.ads.redexgen.p284X.C5320XL.A0s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e9, code lost:
    
        if (r3[2].charAt(5) == r3[7].charAt(5)) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f0, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f1, code lost:
    
        r3 = com.facebook.ads.redexgen.p284X.C5320XL.A0s;
        r3[4] = "14nowEFL6Yk6bTHhGEAerIHyFS";
        r3[5] = "whsLbLpoTkO7JKoY0ylMAK08jN";
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01fe, code lost:
    
        if (r4 == 5) goto L110;
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A4M(int r10, int r11, int r12, int r13, int[] r14, int r15, int r16) throws com.facebook.ads.redexgen.p284X.C3937AS {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5320XL.A4M(int, int, int, int, int[], int, int):void");
    }

    static {
        A0O();
        A0p = false;
        A0q = false;
    }

    public C5320XL(C3921AC c3921ac, InterfaceC3950Af interfaceC3950Af, boolean z) {
        this.A0g = c3921ac;
        this.A0j = (InterfaceC3950Af) C4336HI.A01(interfaceC3950Af);
        this.A0m = z;
        this.A0f = new ConditionVariable(true);
        this.A0h = new C3947Ac(new C5321XM(this, null));
        C5323XO c5323xo = new C5323XO();
        this.A0i = c5323xo;
        C5314XF c5314xf = new C5314XF();
        this.A0k = c5314xf;
        ArrayList<AudioProcessor> toIntPcmAudioProcessors = new ArrayList<>();
        Collections.addAll(toIntPcmAudioProcessors, new C5317XI(), c5323xo, c5314xf);
        Collections.addAll(toIntPcmAudioProcessors, interfaceC3950Af.A5z());
        this.A0o = (InterfaceC3928AJ[]) toIntPcmAudioProcessors.toArray(new InterfaceC3928AJ[toIntPcmAudioProcessors.size()]);
        this.A0n = new InterfaceC3928AJ[]{new C5319XK()};
        this.A00 = 1.0f;
        this.A0D = 0;
        this.A0Q = C3920AB.A04;
        this.A01 = 0;
        this.A0P = C38889f.A04;
        this.A04 = -1;
        this.A0d = new InterfaceC3928AJ[0];
        this.A0e = new ByteBuffer[0];
        this.A0l = new ArrayDeque<>();
    }

    public C5320XL(C3921AC c3921ac, InterfaceC3928AJ[] interfaceC3928AJArr) {
        this(c3921ac, interfaceC3928AJArr, false);
    }

    public C5320XL(C3921AC c3921ac, InterfaceC3928AJ[] interfaceC3928AJArr, boolean z) {
        this(c3921ac, new C5322XN(interfaceC3928AJArr), z);
    }

    public static int A00(int i2, ByteBuffer byteBuffer) {
        if (i2 == 7 || i2 == 8) {
            return C3954Aj.A00(byteBuffer);
        }
        if (i2 == 5) {
            return C3917A8.A00();
        }
        if (i2 == 6) {
            int A03 = C3917A8.A03(byteBuffer);
            String[] strArr = A0s;
            if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[4] = "kQJQgIYBfsXVI0BXiDfXFh8Y0v";
            strArr2[5] = "xmKGBElaJ1P1UFLQWjzE2KvoVx";
            return A03;
        }
        if (i2 == 14) {
            int A02 = C3917A8.A02(byteBuffer);
            if (A02 == -1) {
                return 0;
            }
            int syncframeOffset = C3917A8.A04(byteBuffer, A02);
            return syncframeOffset * 16;
        }
        throw new IllegalStateException(A0I(84, 27, 113) + i2);
    }

    public static int A01(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2) {
        return audioTrack.write(byteBuffer, i2, 1);
    }

    private int A02(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2, long j2) {
        if (this.A0S == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.A0S = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.A0S.putInt(1431633921);
        }
        if (this.A03 == 0) {
            this.A0S.putInt(4, i2);
            this.A0S.putLong(8, 1000 * j2);
            this.A0S.position(0);
            this.A03 = i2;
        }
        int remaining = this.A0S.remaining();
        String[] strArr = A0s;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[6] = "ZxHEhXNaRaOeicOuVS0y7eKtBmJV15x7";
        strArr2[0] = "lpmrRXkhPpBf5A8LovnLhyOg75mNhzFm";
        if (remaining > 0) {
            int avSyncHeaderBytesRemaining = audioTrack.write(this.A0S, remaining, 1);
            if (avSyncHeaderBytesRemaining < 0) {
                this.A03 = 0;
                return avSyncHeaderBytesRemaining;
            }
            if (avSyncHeaderBytesRemaining < remaining) {
                return 0;
            }
        }
        int A01 = A01(audioTrack, byteBuffer, i2);
        if (A01 < 0) {
            this.A03 = 0;
            String[] strArr3 = A0s;
            String str = strArr3[6];
            String str2 = strArr3[0];
            int charAt = str.charAt(5);
            int avSyncHeaderBytesRemaining2 = str2.charAt(5);
            if (charAt != avSyncHeaderBytesRemaining2) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0s;
            strArr4[6] = "98oBXXwj84JUUigMvdtlS6TYqH9EDAiG";
            strArr4[0] = "VyAxkX5UR8Pe4wLdxiezRSIVcQQDizsa";
            return A01;
        }
        int avSyncHeaderBytesRemaining3 = this.A03;
        this.A03 = avSyncHeaderBytesRemaining3 - A01;
        return A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A03() {
        return this.A0X ? this.A0J / this.A0B : this.A0I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A04() {
        return this.A0X ? this.A0L / this.A09 : this.A0K;
    }

    private long A05(long j2) {
        return A08(this.A0j.A7s()) + j2;
    }

    private long A06(long j2) {
        C38889f c38889f;
        long j3;
        long j4;
        long j5;
        C3952Ah c3952Ah = null;
        while (!this.A0l.isEmpty()) {
            C3952Ah checkpoint = this.A0l.getFirst();
            j5 = checkpoint.A01;
            if (j2 < j5) {
                break;
            }
            C3952Ah remove = this.A0l.remove();
            String[] strArr = A0s;
            if (strArr[1].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[1] = "EqLX22Mle1kVg1sX5ZT6YkRLc5f35";
            strArr2[3] = "gdY2b1urbXezKivfsFNrjnMWNzK4t";
            c3952Ah = remove;
        }
        if (c3952Ah != null) {
            c38889f = c3952Ah.A02;
            this.A0P = c38889f;
            j3 = c3952Ah.A01;
            this.A0G = j3;
            j4 = c3952Ah.A00;
            this.A0F = j4 - this.A0H;
        }
        if (this.A0P.A01 == 1.0f) {
            return (this.A0F + j2) - this.A0G;
        }
        if (this.A0l.isEmpty()) {
            return this.A0F + this.A0j.A7H(j2 - this.A0G);
        }
        return this.A0F + C4377Hx.A0C(j2 - this.A0G, this.A0P.A01);
    }

    private long A07(long j2) {
        return (this.A0A * j2) / 1000000;
    }

    private long A08(long j2) {
        return (1000000 * j2) / this.A0A;
    }

    private long A09(long j2) {
        return (1000000 * j2) / this.A06;
    }

    private AudioTrack A0D() {
        AudioAttributes A00;
        if (this.A0b) {
            A00 = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            A00 = this.A0Q.A00();
        }
        AudioFormat build = new AudioFormat.Builder().setChannelMask(this.A07).setEncoding(this.A08).setSampleRate(this.A0A).build();
        int audioSessionId = this.A01;
        if (audioSessionId == 0) {
            audioSessionId = 0;
        }
        return new AudioTrack(A00, build, this.A02, 1, audioSessionId);
    }

    private AudioTrack A0E() throws C3938AT {
        AudioTrack audioTrack;
        if (C4377Hx.A02 >= 21) {
            audioTrack = A0D();
        } else {
            int A03 = C4377Hx.A03(this.A0Q.A03);
            int streamType = this.A01;
            if (streamType == 0) {
                audioTrack = new AudioTrack(A03, this.A0A, this.A07, this.A08, this.A02, 1);
            } else {
                audioTrack = new AudioTrack(A03, this.A0A, this.A07, this.A08, this.A02, 1, this.A01);
            }
        }
        int state = audioTrack.getState();
        if (state == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new C3938AT(state, this.A0A, this.A07, this.A02);
    }

    private void A0J() {
        int i2 = 0;
        while (true) {
            InterfaceC3928AJ[] interfaceC3928AJArr = this.A0d;
            int i3 = interfaceC3928AJArr.length;
            if (i2 < i3) {
                InterfaceC3928AJ interfaceC3928AJ = interfaceC3928AJArr[i2];
                interfaceC3928AJ.flush();
                this.A0e[i2] = interfaceC3928AJ.A7O();
                i2++;
            } else {
                return;
            }
        }
    }

    private void A0K() throws C3938AT {
        C38889f c38889f;
        this.A0f.block();
        AudioTrack A0E = A0E();
        this.A0M = A0E;
        int audioSessionId = A0E.getAudioSessionId();
        if (A0p && C4377Hx.A02 < 21) {
            AudioTrack audioTrack = this.A0N;
            if (audioTrack != null) {
                int audioSessionId2 = audioTrack.getAudioSessionId();
                if (audioSessionId != audioSessionId2) {
                    A0L();
                }
            }
            if (this.A0N == null) {
                this.A0N = A0F(audioSessionId);
            }
        }
        int audioSessionId3 = this.A01;
        if (audioSessionId3 != audioSessionId) {
            this.A01 = audioSessionId;
            InterfaceC3939AU interfaceC3939AU = this.A0R;
            if (interfaceC3939AU != null) {
                interfaceC3939AU.AAd(audioSessionId);
            }
        }
        if (this.A0V) {
            c38889f = this.A0j.A3X(this.A0P);
        } else {
            c38889f = C38889f.A04;
        }
        this.A0P = c38889f;
        A0N();
        C3947Ac c3947Ac = this.A0h;
        AudioTrack audioTrack2 = this.A0M;
        int i2 = this.A08;
        int i3 = this.A09;
        int audioSessionId4 = this.A02;
        c3947Ac.A0G(audioTrack2, i2, i3, audioSessionId4);
        A0M();
    }

    private void A0L() {
        if (this.A0N == null) {
            return;
        }
        AudioTrack audioTrack = this.A0N;
        this.A0N = null;
        new C3949Ae(this, audioTrack).start();
    }

    private void A0M() {
        if (!A0U()) {
            return;
        }
        if (C4377Hx.A02 >= 21) {
            A0Q(this.A0M, this.A00);
            return;
        }
        AudioTrack audioTrack = this.A0M;
        String[] strArr = A0s;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[2] = "RUPACOvpiKp7bcWaTWyqVFSR7GtEantX";
        strArr2[7] = "RzQzoOWLdvYkkdkBCtRhC7yU7hWBsadG";
        A0R(audioTrack, this.A00);
    }

    private void A0N() {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC3928AJ interfaceC3928AJ : A0V()) {
            if (interfaceC3928AJ.A8l()) {
                arrayList.add(interfaceC3928AJ);
            } else {
                interfaceC3928AJ.flush();
            }
        }
        int count = arrayList.size();
        this.A0d = (InterfaceC3928AJ[]) arrayList.toArray(new InterfaceC3928AJ[count]);
        this.A0e = new ByteBuffer[count];
        A0J();
    }

    private void A0P(long j2) throws C3940AV {
        ByteBuffer input;
        int length = this.A0d.length;
        int i2 = length;
        while (i2 >= 0) {
            if (i2 > 0) {
                int count = i2 - 1;
                input = this.A0e[count];
            } else {
                input = this.A0T;
                if (input == null) {
                    input = InterfaceC3928AJ.A00;
                }
            }
            if (i2 == length) {
                A0S(input, j2);
            } else {
                InterfaceC3928AJ interfaceC3928AJ = this.A0d[i2];
                interfaceC3928AJ.AE7(input);
                ByteBuffer A7O = interfaceC3928AJ.A7O();
                this.A0e[i2] = A7O;
                if (A7O.hasRemaining()) {
                    i2++;
                }
            }
            boolean hasRemaining = input.hasRemaining();
            String[] strArr = A0s;
            String str = strArr[4];
            String str2 = strArr[5];
            int index = str.length();
            int count2 = str2.length();
            if (index != count2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "GvJ2yOfBgit1iG3ukbpo3ztMvZtxyKui";
            strArr2[7] = "YNNwMOgGE9szKpvyLkHk1WmQlE5xjnt7";
            if (hasRemaining) {
                return;
            } else {
                i2--;
            }
        }
    }

    public static void A0Q(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    public static void A0R(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c0, code lost:
    
        if (r0 < r2) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0S(java.nio.ByteBuffer r12, long r13) throws com.facebook.ads.redexgen.p284X.C3940AV {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5320XL.A0S(java.nio.ByteBuffer, long):void");
    }

    private boolean A0T() throws C3940AV {
        boolean z = false;
        if (this.A04 == -1) {
            boolean audioProcessorNeedsEndOfStream = this.A0Z;
            this.A04 = audioProcessorNeedsEndOfStream ? 0 : this.A0d.length;
            z = true;
        }
        while (true) {
            int i2 = this.A04;
            InterfaceC3928AJ[] interfaceC3928AJArr = this.A0d;
            if (i2 < interfaceC3928AJArr.length) {
                InterfaceC3928AJ interfaceC3928AJ = interfaceC3928AJArr[i2];
                if (z) {
                    interfaceC3928AJ.AE6();
                }
                A0P(C7963C.TIME_UNSET);
                boolean audioProcessorNeedsEndOfStream2 = interfaceC3928AJ.A8q();
                if (!audioProcessorNeedsEndOfStream2) {
                    return false;
                }
                z = true;
                this.A04++;
            } else {
                ByteBuffer byteBuffer = this.A0U;
                if (byteBuffer != null) {
                    A0S(byteBuffer, C7963C.TIME_UNSET);
                    if (this.A0U != null) {
                        return false;
                    }
                }
                this.A04 = -1;
                return true;
            }
        }
    }

    private boolean A0U() {
        return this.A0M != null;
    }

    private InterfaceC3928AJ[] A0V() {
        if (this.A0a) {
            return this.A0n;
        }
        return this.A0o;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void A54() {
        if (this.A0b) {
            this.A0b = false;
            this.A01 = 0;
            reset();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void A5R(int i2) {
        C4336HI.A04(C4377Hx.A02 >= 21);
        if (this.A0b) {
            int i3 = this.A01;
            String[] strArr = A0s;
            if (strArr[1].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "PS7IBOM7NZDOoVGPPjdQOv1dv3IkizxK";
            strArr2[7] = "jjqtzOvKeeqNL4elNx3MZRV4owozeHXU";
            if (i3 == i2) {
                return;
            }
        }
        this.A0b = true;
        this.A01 = i2;
        reset();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final long A6Y(boolean z) {
        if (!A0U() || this.A0D == 0) {
            return Long.MIN_VALUE;
        }
        long A0C = this.A0h.A0C(z);
        long positionUs = A04();
        return this.A0H + A05(A06(Math.min(A0C, A08(positionUs))));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final C38889f A7Z() {
        return this.A0P;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final boolean A8H(ByteBuffer byteBuffer, long j2) throws C3938AT, C3940AV {
        ByteBuffer byteBuffer2 = this.A0T;
        C4336HI.A03(byteBuffer2 == null || byteBuffer == byteBuffer2);
        boolean A0U = A0U();
        String[] strArr = A0s;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[6] = "RcCB0XsFwDDOAw3euoH2B524NJP5PtQP";
        strArr2[0] = "S6sRDXDIUBrBns4w0IFsbKHJgfJaiswv";
        if (!A0U) {
            A0K();
            if (this.A0Y) {
                ADs();
            }
        }
        if (!this.A0h.A0L(A04())) {
            return false;
        }
        ByteBuffer byteBuffer3 = this.A0T;
        String A0I = A0I(6, 10, 25);
        if (byteBuffer3 == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.A0X && this.A05 == 0) {
                int A00 = A00(this.A08, byteBuffer);
                this.A05 = A00;
                if (A00 == 0) {
                    return true;
                }
            }
            if (this.A0O != null) {
                if (!A0T()) {
                    return false;
                }
                C38889f c38889f = this.A0O;
                this.A0O = null;
                this.A0l.add(new C3952Ah(this.A0j.A3X(c38889f), Math.max(0L, j2), A08(A04()), null));
                A0N();
            }
            if (this.A0D == 0) {
                this.A0H = Math.max(0L, j2);
                this.A0D = 1;
            } else {
                long expectedPresentationTimeUs = this.A0H + A09(A03());
                if (this.A0D == 1 && Math.abs(expectedPresentationTimeUs - j2) > 200000) {
                    Log.e(A0I, A0I(16, 33, 97) + expectedPresentationTimeUs + A0I(0, 6, 7) + j2 + A0I(138, 1, 79));
                    this.A0D = 2;
                }
                if (this.A0D == 2) {
                    this.A0H += j2 - expectedPresentationTimeUs;
                    this.A0D = 1;
                    InterfaceC3939AU interfaceC3939AU = this.A0R;
                    if (interfaceC3939AU != null) {
                        interfaceC3939AU.ACT();
                    }
                }
            }
            if (this.A0X) {
                this.A0J += byteBuffer.remaining();
            } else {
                this.A0I += this.A05;
            }
            this.A0T = byteBuffer;
        }
        if (!this.A0Z) {
            A0S(this.A0T, j2);
        } else {
            A0P(j2);
        }
        if (!this.A0T.hasRemaining()) {
            this.A0T = null;
            return true;
        }
        if (this.A0h.A0K(A04())) {
            Log.w(A0I, A0I(55, 29, 22));
            reset();
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void A8K() {
        if (this.A0D == 1) {
            this.A0D = 2;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final boolean A8P() {
        if (A0U()) {
            boolean A0J = this.A0h.A0J(A04());
            String[] strArr = A0s;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[4] = "9qaAbWK7Rz0EURQ8gVPoKZJ79p";
            strArr2[5] = "PQsLZF4zdgMsSCMdKk30KO6aPE";
            if (A0J) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final boolean A8p(int i2) {
        if (C4377Hx.A0c(i2)) {
            return i2 != 4 || C4377Hx.A02 >= 21;
        }
        C3921AC c3921ac = this.A0g;
        return c3921ac != null && c3921ac.A04(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final boolean A8q() {
        return !A0U() || (this.A0W && !A8P());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void ADs() {
        this.A0Y = true;
        if (A0U()) {
            this.A0h.A0E();
            this.A0M.play();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void ADt() throws C3940AV {
        if (!this.A0W && A0U() && A0T()) {
            this.A0h.A0F(A04());
            String[] strArr = A0s;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[1] = "3Beu4rQqJml6K6p71ugtSnl6z4kve";
            strArr2[3] = "vTiWK9GhFZyDb3TQGI4eNztci47gx";
            this.A0M.stop();
            this.A03 = 0;
            this.A0W = true;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void AEO() {
        reset();
        A0L();
        for (InterfaceC3928AJ interfaceC3928AJ : this.A0o) {
            interfaceC3928AJ.reset();
        }
        for (InterfaceC3928AJ interfaceC3928AJ2 : this.A0n) {
            interfaceC3928AJ2.reset();
        }
        this.A01 = 0;
        this.A0Y = false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void AF8(C3920AB c3920ab) {
        if (this.A0Q.equals(c3920ab)) {
            return;
        }
        this.A0Q = c3920ab;
        if (this.A0b) {
            return;
        }
        reset();
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void AFJ(InterfaceC3939AU interfaceC3939AU) {
        this.A0R = interfaceC3939AU;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final C38889f AFP(C38889f c38889f) {
        if (A0U() && !this.A0V) {
            C38889f c38889f2 = C38889f.A04;
            this.A0P = c38889f2;
            return c38889f2;
        }
        C38889f c38889f3 = this.A0O;
        String[] strArr = A0s;
        if (strArr[6].charAt(5) != strArr[0].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[1] = "qknQOXr2sfI1wZbS1fFTxKCHwtwOF";
        strArr2[3] = "6hx8Cx11JAWA8IEiphxLzKnZtiWJj";
        if (c38889f3 == null) {
            if (!this.A0l.isEmpty()) {
                c38889f3 = this.A0l.getLast().A02;
            } else {
                c38889f3 = this.A0P;
            }
        }
        boolean equals = c38889f.equals(c38889f3);
        String[] strArr3 = A0s;
        if (strArr3[6].charAt(5) != strArr3[0].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0s;
        strArr4[4] = "rapNwYGl5aH6wSWwsREtxqAYY9";
        strArr4[5] = "Swk5nrnVyktI66zCHmEiilSuas";
        if (!equals) {
            if (A0U()) {
                this.A0O = c38889f;
            } else {
                C38889f lastSetPlaybackParameters = this.A0j.A3X(c38889f);
                this.A0P = lastSetPlaybackParameters;
            }
        }
        C38889f lastSetPlaybackParameters2 = this.A0P;
        return lastSetPlaybackParameters2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void pause() {
        this.A0Y = false;
        if (A0U() && this.A0h.A0I()) {
            AudioTrack audioTrack = this.A0M;
            String[] strArr = A0s;
            if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "3LzsBOqgGe30i16a9NIVlDJcub4Z4Vvr";
            strArr2[7] = "hMaFPO8QBdBmzyeIOXtEGbbLXROtxATQ";
            audioTrack.pause();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void reset() {
        C38889f c38889f;
        if (A0U()) {
            this.A0J = 0L;
            this.A0I = 0L;
            this.A0L = 0L;
            this.A0K = 0L;
            this.A05 = 0;
            C38889f c38889f2 = this.A0O;
            if (c38889f2 != null) {
                this.A0P = c38889f2;
                String[] strArr = A0s;
                if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0s;
                strArr2[1] = "rnKZk3c8Taby0V4iUj7wGFJub43iz";
                strArr2[3] = "VEk4k7rPnS3kvq1QwagsAStWXQ6pG";
                this.A0O = null;
            } else if (!this.A0l.isEmpty()) {
                c38889f = this.A0l.getLast().A02;
                this.A0P = c38889f;
            }
            this.A0l.clear();
            this.A0F = 0L;
            this.A0G = 0L;
            this.A0T = null;
            this.A0U = null;
            A0J();
            this.A0W = false;
            this.A04 = -1;
            this.A0S = null;
            this.A03 = 0;
            this.A0D = 0;
            if (this.A0h.A0H()) {
                this.A0M.pause();
            }
            AudioTrack audioTrack = this.A0M;
            this.A0M = null;
            this.A0h.A0D();
            this.A0f.close();
            new C3948Ad(this, audioTrack).start();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3941AW
    public final void setVolume(float f2) {
        if (this.A00 != f2) {
            this.A00 = f2;
            A0M();
        }
    }
}
