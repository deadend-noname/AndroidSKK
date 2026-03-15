package jp.deadend.noname.skk.engine

// ASCIIモード
object SKKASCIIState : SKKState {
    override val isTransient = false
    override val icon = 0

    override fun handleKanaKey(context: SKKEngine) = context.changeState(SKKHiraganaState)

    override fun processKey(context: SKKEngine, pcode: Int) {
        if (pcode == SKKCyrillicState.KEYCODE_TOGGLE_CYRILLIC) {
            context.changeState(SKKCyrillicState)
        } else {
            context.commitTextSKK(pcode.toChar().toString())
        }
    }

    override fun afterBackspace(context: SKKEngine) {}

    override fun handleCancel(context: SKKEngine) = false
}
