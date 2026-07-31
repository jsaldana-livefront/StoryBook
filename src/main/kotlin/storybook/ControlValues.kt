package storybook

import androidx.compose.runtime.snapshots.SnapshotStateMap

class ControlValues(private val values: SnapshotStateMap<Control<*>, Any?>) {

    @Suppress("UNCHECKED_CAST")
    operator fun <T> get(control: Control<T>): T = values[control] as? T ?: control.default

    fun <T> set(control: Control<T>, value: T) {
        values[control] = value
    }
}
