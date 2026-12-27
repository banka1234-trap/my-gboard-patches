package app.template.patches.noanim

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

object ImeCreateFingerprint : Fingerprint(
    definingClass = "Lcom/android/inputmethod/latin/LatinIME;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf()
)

@Suppress("unused")
val noAnimPatch = patch(
    name = "No keyboard animation",
    description = "Removes keyboard window animation.",
    default = true
) {
    extendWith("extensions/extension.mpe")

    execute {
        val method = ImeCreateFingerprint.method
        val i = method.instructions.indexOfFirst {
            ((it as? ReferenceInstruction)?.reference as? MethodReference)?.name == "onCreate"
        }
        check(i >= 0) { "super.onCreate not found" }
        method.addInstructions(
            i + 1,
            "invoke-static/range { p0 .. p0 }, Lapp/template/extension/NoAnim;->apply(Landroid/inputmethodservice/InputMethodService;)V"
        )
    }
}
