package com.amazon.device.ads;

import android.util.Base64;
import com.amazon.device.ads.AdRegistration;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class DTBGDPREncoder {
    private static final int AMAZON_CONSENT_STRING_VERSION_VALUE = 1;
    private static final int CMP_INDICATOR_RANGE = 4;
    private static final int CMP_INDICATOR_START_INDEX = 11;
    private static final int CONSENT_STATUS_INDICATOR_RANGE = 3;
    private static final int CONSENT_STATUS_START_INDEX = 15;
    private static final int CONSENT_STRING_VERSION_INDICATOR_RANGE = 5;
    private static final int CONSENT_STRING_VERSION_START_INDEX = 6;
    private static final int EXPLICIT_NO_VALUE = 0;
    private static final int EXPLICIT_YES_VALUE = 7;
    private static final int GOOGLE_CMP_VALUE = 1;
    private static final int MAX_VENDOR_ID_INDICATOR_RANGE = 14;
    private static final int MAX_VENDOR_ID_START_INDEX = 18;
    private static final int MOPUB_CMP_VALUE = 2;
    private static final int TOTAL_NUMBER_OF_BITS_FOR_META_INFO = 32;
    private static final int UNKNOWN_CONSENT_STATUS_VALUE = 1;

    DTBGDPREncoder() {
    }

    static String getEncodedNonIABConsentString(List<Integer> list) {
        String encodedBinaryString = getEncodedBinaryString(list);
        int length = encodedBinaryString.length();
        byte[] bArr = new byte[(length / 8) + ((length % 8 == 0 ? 1 : 0) ^ 1)];
        for (int i2 = 0; i2 < length; i2++) {
            if (encodedBinaryString.charAt(i2) == '1') {
                setBit(bArr, i2);
            } else {
                unsetBit(bArr, i2);
            }
        }
        return Base64.encodeToString(bArr, 11).trim();
    }

    static void setBit(byte[] bArr, int i2) {
        int i3 = i2 / 8;
        bArr[i3] = (byte) ((1 << ((((i3 + 1) * 8) - i2) - 1)) | bArr[i3]);
    }

    static void unsetBit(byte[] bArr, int i2) {
        int i3 = i2 / 8;
        bArr[i3] = (byte) ((~(1 << ((((i3 + 1) * 8) - i2) - 1))) & bArr[i3]);
    }

    static String getEncodedBinaryString(List<Integer> list) {
        String binaryStringBasedOnPositions = getBinaryStringBasedOnPositions(list);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 32; i2++) {
            sb.append("0");
        }
        setBitSetBasedOnConsentStringVersion(sb);
        setBitSetBasedOnCMPFlavor(sb);
        setBitSetBasedOnConsentStatus(sb);
        if (binaryStringBasedOnPositions.length() >= 1) {
            setBitSetBasedOnMaxVendorID(sb, binaryStringBasedOnPositions.length() - 1);
        }
        sb.append(binaryStringBasedOnPositions);
        return sb.toString();
    }

    static void setBitSetBasedOnConsentStringVersion(StringBuilder sb) {
        sb.replace(6, 11, getValidPaddedStringForInt(1, 5));
    }

    static void setBitSetBasedOnCMPFlavor(StringBuilder sb) {
        AdRegistration.CMPFlavor cMPFlavor = AdRegistration.getCMPFlavor();
        if (cMPFlavor == AdRegistration.CMPFlavor.GOOGLE_CMP || cMPFlavor == AdRegistration.CMPFlavor.ADMOB_CMP) {
            sb.replace(11, 15, getValidPaddedStringForInt(1, 4));
        } else if (cMPFlavor == AdRegistration.CMPFlavor.MOPUB_CMP) {
            sb.replace(11, 15, getValidPaddedStringForInt(2, 4));
        }
    }

    static void setBitSetBasedOnConsentStatus(StringBuilder sb) {
        AdRegistration.ConsentStatus consentStatus = AdRegistration.getConsentStatus();
        if (consentStatus == AdRegistration.ConsentStatus.EXPLICIT_YES) {
            sb.replace(15, 18, getValidPaddedStringForInt(7, 3));
        } else if (consentStatus == AdRegistration.ConsentStatus.EXPLICIT_NO) {
            sb.replace(15, 18, getValidPaddedStringForInt(0, 3));
        } else {
            sb.replace(15, 18, getValidPaddedStringForInt(1, 3));
        }
    }

    static void setBitSetBasedOnMaxVendorID(StringBuilder sb, int i2) {
        sb.replace(18, 32, getValidPaddedStringForInt(i2, 14));
    }

    static String getBinaryStringBasedOnPositions(List<Integer> list) {
        if (list.isEmpty()) {
            return "";
        }
        int intValue = ((Integer) Collections.max(list)).intValue() + 1;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < intValue; i2++) {
            sb.append("0");
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            sb.setCharAt(it.next().intValue(), '1');
        }
        return sb.toString();
    }

    static String getValidPaddedStringForInt(int i2, int i3) {
        String binaryString = Integer.toBinaryString(i2);
        String str = "";
        for (int i4 = 0; i4 < i3 - binaryString.length(); i4++) {
            str = str + "0";
        }
        return str + binaryString;
    }
}
