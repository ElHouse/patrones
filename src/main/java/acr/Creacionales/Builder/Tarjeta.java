package acr.Creacionales.Builder;

public class Tarjeta {

    private final String number;
    private final String name;
    private final String expire;
    private final String code;

    private Tarjeta(BuilderTarjeta builderTarjeta) {
        this.name = builderTarjeta.name;
        this.expire = builderTarjeta.expire;
        this.code = builderTarjeta.code;
        this.number = builderTarjeta.number;
    }

    public static class BuilderTarjeta {

        private String number;
        private String name;
        private String expire;
        private String code;

        //Builder para campos obligatorios
        public BuilderTarjeta(String number) {
            this.number = number;
        }

        public BuilderTarjeta name(String name) {
            this.name = name;
            return this;
        }

        public BuilderTarjeta expire(String expire) {
            this.expire = expire;
            return this;
        }

        public BuilderTarjeta code(String code) {
            this.code = code;
            return this;
        }

        public Tarjeta build() {
            return new Tarjeta(this);
        }
    }

    @Override
    public String toString() {
        return "Tarjeta{" +
                "number='" + number + '\'' +
                ", name='" + name + '\'' +
                ", expire='" + expire + '\'' +
                ", code='" + code + '\'' +
                '}';
    }
}
