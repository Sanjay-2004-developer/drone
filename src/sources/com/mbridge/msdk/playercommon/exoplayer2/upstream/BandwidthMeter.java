package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* loaded from: classes3.dex */
public interface BandwidthMeter {

    public interface EventListener {
        void onBandwidthSample(int i2, long j2, long j3);
    }

    long getBitrateEstimate();
}
