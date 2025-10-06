package com.inuker.bluetooth.library.connect.listener;

import com.inuker.bluetooth.library.model.BleGattProfile;

/* loaded from: classes3.dex */
public interface ServiceDiscoverListener extends GattResponseListener {
    void onServicesDiscovered(int i2, BleGattProfile bleGattProfile);
}
