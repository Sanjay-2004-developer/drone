package com.applovin.exoplayer2.ui;

/* loaded from: classes.dex */
public interface k {

    public interface a {
        void a(k kVar, long j2);

        void a(k kVar, long j2, boolean z);

        void b(k kVar, long j2);
    }

    void a(a aVar);

    void a(long[] jArr, boolean[] zArr, int i2);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j2);

    void setDuration(long j2);

    void setEnabled(boolean z);

    void setPosition(long j2);
}
