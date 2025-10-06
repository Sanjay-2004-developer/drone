package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes3.dex */
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* renamed from: c */
    private final int f13425c;

    /* renamed from: d */
    private final int f13426d;

    /* renamed from: k0 */
    private final long f13427k0;

    /* renamed from: k1 */
    private final long f13428k1;

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    SipHashFunction(int i2, int i3, long j2, long j3) {
        Preconditions.checkArgument(i2 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i2);
        Preconditions.checkArgument(i3 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i3);
        this.f13425c = i2;
        this.f13426d = i3;
        this.f13427k0 = j2;
        this.f13428k1 = j3;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f13425c, this.f13426d, this.f13427k0, this.f13428k1);
    }

    public String toString() {
        int i2 = this.f13425c;
        int i3 = this.f13426d;
        long j2 = this.f13427k0;
        long j3 = this.f13428k1;
        StringBuilder sb = new StringBuilder(81);
        sb.append("Hashing.sipHash");
        sb.append(i2);
        sb.append(i3);
        sb.append("(");
        sb.append(j2);
        sb.append(", ");
        sb.append(j3);
        sb.append(")");
        return sb.toString();
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f13425c == sipHashFunction.f13425c && this.f13426d == sipHashFunction.f13426d && this.f13427k0 == sipHashFunction.f13427k0 && this.f13428k1 == sipHashFunction.f13428k1;
    }

    public int hashCode() {
        return (int) ((((getClass().hashCode() ^ this.f13425c) ^ this.f13426d) ^ this.f13427k0) ^ this.f13428k1);
    }

    private static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* renamed from: b */
        private long f13429b;

        /* renamed from: c */
        private final int f13430c;

        /* renamed from: d */
        private final int f13431d;
        private long finalM;

        /* renamed from: v0 */
        private long f13432v0;

        /* renamed from: v1 */
        private long f13433v1;

        /* renamed from: v2 */
        private long f13434v2;

        /* renamed from: v3 */
        private long f13435v3;

        SipHasher(int i2, int i3, long j2, long j3) {
            super(8);
            this.f13429b = 0L;
            this.finalM = 0L;
            this.f13430c = i2;
            this.f13431d = i3;
            this.f13432v0 = 8317987319222330741L ^ j2;
            this.f13433v1 = 7237128888997146477L ^ j3;
            this.f13434v2 = 7816392313619706465L ^ j2;
            this.f13435v3 = 8387220255154660723L ^ j3;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void process(ByteBuffer byteBuffer) {
            this.f13429b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void processRemaining(ByteBuffer byteBuffer) {
            this.f13429b += byteBuffer.remaining();
            int i2 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (byteBuffer.get() & 255) << i2;
                i2 += 8;
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected HashCode makeHash() {
            long j2 = this.finalM ^ (this.f13429b << 56);
            this.finalM = j2;
            processM(j2);
            this.f13434v2 ^= 255;
            sipRound(this.f13431d);
            return HashCode.fromLong(((this.f13432v0 ^ this.f13433v1) ^ this.f13434v2) ^ this.f13435v3);
        }

        private void processM(long j2) {
            this.f13435v3 ^= j2;
            sipRound(this.f13430c);
            this.f13432v0 = j2 ^ this.f13432v0;
        }

        private void sipRound(int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = this.f13432v0;
                long j3 = this.f13433v1;
                this.f13432v0 = j2 + j3;
                this.f13434v2 += this.f13435v3;
                this.f13433v1 = Long.rotateLeft(j3, 13);
                long rotateLeft = Long.rotateLeft(this.f13435v3, 16);
                long j4 = this.f13433v1;
                long j5 = this.f13432v0;
                this.f13433v1 = j4 ^ j5;
                this.f13435v3 = rotateLeft ^ this.f13434v2;
                long rotateLeft2 = Long.rotateLeft(j5, 32);
                long j6 = this.f13434v2;
                long j7 = this.f13433v1;
                this.f13434v2 = j6 + j7;
                this.f13432v0 = rotateLeft2 + this.f13435v3;
                this.f13433v1 = Long.rotateLeft(j7, 17);
                long rotateLeft3 = Long.rotateLeft(this.f13435v3, 21);
                long j8 = this.f13433v1;
                long j9 = this.f13434v2;
                this.f13433v1 = j8 ^ j9;
                this.f13435v3 = rotateLeft3 ^ this.f13432v0;
                this.f13434v2 = Long.rotateLeft(j9, 32);
            }
        }
    }
}
