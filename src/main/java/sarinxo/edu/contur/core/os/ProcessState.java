package sarinxo.edu.contur.core.os;

/**
 * Возможные состояния процесса
 */
public enum ProcessState {
    NEW,        // создан
    READY,      // готов к выполнению
    RUNNING,    // выполняется
    WAITING,    // ожидание ресурса
    TERMINATED, // завершён
    BLOCKED,    // заблокирован
}
