package modelo;

public enum PaqueteStatus {
    RECIBIDO, ALMACENADO, CLASIFICANDO, CLASIFICADO, EMPAQUETANDO, EMPAQUETADO,
    EN_EXPEDICION, EN_REPARTO, NUEVO_INTENTO, ENTREGADO, DEVUELTO;

    public boolean canChangeTo(PaqueteStatus status) {
        switch (this) {
            case RECIBIDO:
                return status == ALMACENADO;
            case ALMACENADO:
                return status == CLASIFICANDO;
            case CLASIFICANDO:
                return status == CLASIFICADO;
            case CLASIFICADO:
                return status == EMPAQUETANDO;
            case EMPAQUETANDO:
                return status == EMPAQUETADO;
            case EMPAQUETADO:
                return status == EN_EXPEDICION;
            case EN_EXPEDICION:
                return status == EN_REPARTO;
            case EN_REPARTO:
                return status == ENTREGADO || status == NUEVO_INTENTO;
            case NUEVO_INTENTO:
                return status == EN_REPARTO || status == DEVUELTO;
            default:
                return false;
        }
    }

}
