package com.inuker.bluetooth.library.connect.response;

import java.util.UUID;

/* loaded from: classes3.dex */
public interface BleNotifyResponse extends BleResponse {
    void onNotify(UUID uuid, UUID uuid2, byte[] bArr);
}
