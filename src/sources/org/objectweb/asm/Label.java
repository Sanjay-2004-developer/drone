package org.objectweb.asm;

import kotlin.UShort;

/* loaded from: classes4.dex */
public class Label {
    static final Label EMPTY_LIST = new Label();
    static final int FLAG_DEBUG_ONLY = 1;
    static final int FLAG_JUMP_TARGET = 2;
    static final int FLAG_REACHABLE = 8;
    static final int FLAG_RESOLVED = 4;
    static final int FLAG_SUBROUTINE_CALLER = 16;
    static final int FLAG_SUBROUTINE_END = 64;
    static final int FLAG_SUBROUTINE_START = 32;
    static final int FORWARD_REFERENCES_CAPACITY_INCREMENT = 6;
    static final int FORWARD_REFERENCE_HANDLE_MASK = 268435455;
    static final int FORWARD_REFERENCE_TYPE_MASK = -268435456;
    static final int FORWARD_REFERENCE_TYPE_SHORT = 268435456;
    static final int FORWARD_REFERENCE_TYPE_WIDE = 536870912;
    static final int LINE_NUMBERS_CAPACITY_INCREMENT = 4;
    int bytecodeOffset;
    short flags;
    private int[] forwardReferences;
    Frame frame;
    public Object info;
    short inputStackSize;
    private short lineNumber;
    Label nextBasicBlock;
    Label nextListElement;
    private int[] otherLineNumbers;
    Edge outgoingEdges;
    short outputStackMax;
    short outputStackSize;
    short subroutineId;

    public int getOffset() {
        if ((this.flags & 4) == 0) {
            throw new IllegalStateException("Label offset position has not been resolved yet");
        }
        return this.bytecodeOffset;
    }

    final Label getCanonicalInstance() {
        Frame frame = this.frame;
        return frame == null ? this : frame.owner;
    }

    final void addLineNumber(int i2) {
        if (this.lineNumber == 0) {
            this.lineNumber = (short) i2;
            return;
        }
        if (this.otherLineNumbers == null) {
            this.otherLineNumbers = new int[4];
        }
        int[] iArr = this.otherLineNumbers;
        int i3 = iArr[0] + 1;
        iArr[0] = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 4];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.otherLineNumbers = iArr2;
        }
        this.otherLineNumbers[i3] = i2;
    }

    final void accept(MethodVisitor methodVisitor, boolean z) {
        short s2;
        methodVisitor.visitLabel(this);
        if (!z || (s2 = this.lineNumber) == 0) {
            return;
        }
        methodVisitor.visitLineNumber(s2 & UShort.MAX_VALUE, this);
        if (this.otherLineNumbers == null) {
            return;
        }
        int i2 = 1;
        while (true) {
            int[] iArr = this.otherLineNumbers;
            if (i2 > iArr[0]) {
                return;
            }
            methodVisitor.visitLineNumber(iArr[i2], this);
            i2++;
        }
    }

    final void put(ByteVector byteVector, int i2, boolean z) {
        if ((this.flags & 4) != 0) {
            if (z) {
                byteVector.putInt(this.bytecodeOffset - i2);
                return;
            } else {
                byteVector.putShort(this.bytecodeOffset - i2);
                return;
            }
        }
        if (z) {
            addForwardReference(i2, FORWARD_REFERENCE_TYPE_WIDE, byteVector.length);
            byteVector.putInt(-1);
        } else {
            addForwardReference(i2, FORWARD_REFERENCE_TYPE_SHORT, byteVector.length);
            byteVector.putShort(-1);
        }
    }

    private void addForwardReference(int i2, int i3, int i4) {
        if (this.forwardReferences == null) {
            this.forwardReferences = new int[6];
        }
        int[] iArr = this.forwardReferences;
        int i5 = iArr[0];
        if (i5 + 2 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.forwardReferences = iArr2;
        }
        int[] iArr3 = this.forwardReferences;
        int i6 = i5 + 1;
        iArr3[i6] = i2;
        int i7 = i6 + 1;
        iArr3[i7] = i3 | i4;
        iArr3[0] = i7;
    }

    final boolean resolve(byte[] bArr, int i2) {
        this.flags = (short) (this.flags | 4);
        this.bytecodeOffset = i2;
        int[] iArr = this.forwardReferences;
        boolean z = false;
        if (iArr == null) {
            return false;
        }
        for (int i3 = iArr[0]; i3 > 0; i3 -= 2) {
            int[] iArr2 = this.forwardReferences;
            int i4 = iArr2[i3 - 1];
            int i5 = iArr2[i3];
            int i6 = i2 - i4;
            int i7 = FORWARD_REFERENCE_HANDLE_MASK & i5;
            if ((i5 & FORWARD_REFERENCE_TYPE_MASK) == FORWARD_REFERENCE_TYPE_SHORT) {
                if (i6 < -32768 || i6 > 32767) {
                    int i8 = bArr[i4] & 255;
                    if (i8 < 198) {
                        bArr[i4] = (byte) (i8 + 49);
                    } else {
                        bArr[i4] = (byte) (i8 + 20);
                    }
                    z = true;
                }
                bArr[i7] = (byte) (i6 >>> 8);
                bArr[i7 + 1] = (byte) i6;
            } else {
                int i9 = i7 + 1;
                bArr[i7] = (byte) (i6 >>> 24);
                int i10 = i9 + 1;
                bArr[i9] = (byte) (i6 >>> 16);
                bArr[i10] = (byte) (i6 >>> 8);
                bArr[i10 + 1] = (byte) i6;
            }
        }
        return z;
    }

    final void markSubroutine(short s2) {
        this.nextListElement = EMPTY_LIST;
        Label label = this;
        while (label != EMPTY_LIST) {
            Label label2 = label.nextListElement;
            label.nextListElement = null;
            if (label.subroutineId == 0) {
                label.subroutineId = s2;
                label = label.pushSuccessors(label2);
            } else {
                label = label2;
            }
        }
    }

    final void addSubroutineRetSuccessors(Label label) {
        Label label2 = EMPTY_LIST;
        this.nextListElement = label2;
        Label label3 = label2;
        Label label4 = this;
        while (label4 != EMPTY_LIST) {
            Label label5 = label4.nextListElement;
            label4.nextListElement = label3;
            if ((label4.flags & 64) != 0 && label4.subroutineId != label.subroutineId) {
                label4.outgoingEdges = new Edge(label4.outputStackSize, label.outgoingEdges.successor, label4.outgoingEdges);
            }
            label3 = label4;
            label4 = label4.pushSuccessors(label5);
        }
        while (label3 != EMPTY_LIST) {
            Label label6 = label3.nextListElement;
            label3.nextListElement = null;
            label3 = label6;
        }
    }

    private Label pushSuccessors(Label label) {
        Edge edge = this.outgoingEdges;
        while (edge != null) {
            if (!((this.flags & 16) != 0 && edge == this.outgoingEdges.nextEdge) && edge.successor.nextListElement == null) {
                edge.successor.nextListElement = label;
                label = edge.successor;
            }
            edge = edge.nextEdge;
        }
        return label;
    }

    public String toString() {
        return "L" + System.identityHashCode(this);
    }
}
