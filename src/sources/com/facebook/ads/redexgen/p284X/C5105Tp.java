package com.facebook.ads.redexgen.p284X;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.EditText;
import androidx.core.view.InputDeviceCompat;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Tp */
/* loaded from: assets/audience_network.dex */
public class C5105Tp implements InterfaceC4605Lk {
    public static byte[] A04;
    public C5370Y9 A00;
    public C38028F A01;
    public InterfaceC4912Qh A02;
    public final Executor A03;

    static {
        A06();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 127);
        }
        return new String(copyOfRange);
    }

    public static void A06() {
        A04 = new byte[]{107, 110, 110, 104, 109, 96, 104, 106, 111, 107, 106, 105, 110, 104, 107, 64, 75, 69, 66, 65, 71, 70, 64, 66, 74, 74, 71, 70, 65, 70, 64, 79, 69, 79, 67, 69, 79, 66, 70, 79, 79, 65, 79, 70, 71, 10, 79, 20, 16, 68, 79, 23, 71, 16, 68, 65, 66, 67, 65, 66, 64, 23, 64, 21, 64, 70, 18, 65, 70, 65, 16, 67, 20, 21, 68, 69, 21, 68, 116, 86, 89, 84, 82, 91, 30, 50, 42, 115, 60, 39, 59, 54, 33, 32, 115, Utf8.REPLACEMENT_BYTE, 60, 52, 58, Base64.padSymbol, 115, 50, 32, 115, 42, 60, 38, 115, 39, 60, 115, 55, 54, 49, 38, 52, 108, 115, 27, 60, 36, 115, 55, 60, 115, 42, 60, 38, 115, 33, 54, 35, 33, 60, 55, 38, 48, 54, 115, 39, 59, 54, 115, 58, 32, 32, 38, 54, 108, 83, 101, 110, 100, 32, 82, 101, 112, 111, 114, 116, 52, 11, 2, 23, 67, 43, 2, 19, 19, 6, 13, 6, 7, 92, 27, 25, 25, 31, 9, 9, 37, 14, 21, 17, 31, 20, 14, 12, 25, 8, 10, 2, 31, 20, 50, 4, 9, 42, 37, 32, 44, 39, Base64.padSymbol, 22, Base64.padSymbol, 32, 36, 44, 90, 85, 80, 92, 87, 77, 102, 77, 86, 82, 92, 87, 108, 96, 97, 105, 102, 104, 80, 102, 107, 32, 33, 55, 39, 54, 45, 52, 48, 45, 43, 42, Base64.padSymbol, 53, 36, 49, 52, 49, 36, 49, 116, 112, 106, 122, 70, 112, 119, Byte.MAX_VALUE, 118, 106, 108, 122, 109, 64, 118, 123, 122, 113, 107, 118, 121, 118, 122, 109};
    }

    public C5105Tp(Executor executor, C38028F c38028f, C5371YA c5371ya) {
        C5370Y9 A01 = c5371ya.A01();
        this.A00 = A01;
        this.A02 = C4930Qz.A01(A01);
        this.A03 = executor;
        this.A01 = c38028f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A02(String str) {
        C4926Qv c4926Qv = new C4926Qv();
        C4926Qv c4926Qv2 = new C4926Qv();
        C4926Qv c4926Qv3 = new C4926Qv();
        c4926Qv.put(A03(InputDeviceCompat.SOURCE_KEYBOARD, 15, 96), C367962.A00().A03());
        c4926Qv.put(A03(220, 9, 112), A03(15, 15, 13));
        c4926Qv.put(A03(Opcodes.INVOKEDYNAMIC, 11, 18), A03(0, 15, 38));
        c4926Qv.put(A03(Opcodes.FRETURN, 12, 5), A03(30, 48, 9));
        c4926Qv.put(A03(Opcodes.MULTIANEWARRAY, 11, 54), (System.currentTimeMillis() / 1000) + A03(0, 0, 125));
        String A07 = this.A01.A07();
        if (A07 != null) {
            c4926Qv3.put(A03(208, 12, 70), A07);
        }
        c4926Qv2.put(A03(229, 11, 59), str);
        c4926Qv2.put(A03(248, 9, 102), C4559L0.A01(c4926Qv3));
        c4926Qv.A04(A03(PsExtractor.VIDEO_STREAM_MASK, 8, 47), C4559L0.A01(c4926Qv2));
        return c4926Qv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(C38028F c38028f) {
        this.A01 = c38028f;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4605Lk
    public final void ACv() {
        Activity A00 = ActivityUtils.A00();
        if (A00 == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(A00);
        builder.setTitle(A03(Opcodes.IF_ICMPNE, 14, 28));
        EditText editText = new EditText(A00);
        editText.setSingleLine(false);
        editText.setImeOptions(1073741824);
        editText.setHint(A03(84, 65, 44));
        editText.setMaxLines(2);
        editText.setMinLines(2);
        builder.setView(editText);
        builder.setNegativeButton(A03(78, 6, 72), new DialogInterfaceOnClickListenerC4602Lh(this));
        builder.setPositiveButton(A03(Opcodes.FCMPL, 11, 127), new DialogInterfaceOnClickListenerC4603Li(this, editText));
        builder.create().show();
    }
}
