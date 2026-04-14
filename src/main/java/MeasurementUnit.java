public enum MeasurementUnit {
    METER("m", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value;
        }

        @Override
        public double fromBase(double value) {
            return value;
        }
    },
    KILOMETER("km", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value * 1000;
        }

        @Override
        public double fromBase(double value) {
            return value / 1000;
        }
    },
    CENTIMETER("cm", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value / 100;
        }

        @Override
        public double fromBase(double value) {
            return value * 100;
        }
    },
    MILLIMETER("mm", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value / 1000;
        }

        @Override
        public double fromBase(double value) {
            return value * 1000;
        }
    },
    INCH("in", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value * 0.0254;
        }

        @Override
        public double fromBase(double value) {
            return value / 0.0254;
        }
    },
    FOOT("ft", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value * 0.3048;
        }

        @Override
        public double fromBase(double value) {
            return value / 0.3048;
        }
    },
    MILE("mi", UnitType.LENGTH) {
        @Override
        public double toBase(double value) {
            return value * 1609.344;
        }

        @Override
        public double fromBase(double value) {
            return value / 1609.344;
        }
    },

    GRAM("g", UnitType.MASS) {
        @Override
        public double toBase(double value) {
            return value;
        }

        @Override
        public double fromBase(double value) {
            return value;
        }
    },
    KILOGRAM("kg", UnitType.MASS) {
        @Override
        public double toBase(double value) {
            return value * 1000;
        }

        @Override
        public double fromBase(double value) {
            return value / 1000;
        }
    },
    MILLIGRAM("mg", UnitType.MASS) {
        @Override
        public double toBase(double value) {
            return value / 1000;
        }

        @Override
        public double fromBase(double value) {
            return value * 1000;
        }
    },

    KALVIN("K", UnitType.TEMPERATURE) {
        @Override
        public double toBase(double value) {
            return value;
        }

        @Override
        public double fromBase(double value) {
            return value;
        }
    },
    CELSIUS("°C", UnitType.TEMPERATURE) {
        @Override
        public double toBase(double value) {
            return value + 273.15;
        }

        @Override
        public double fromBase(double value) {
            return value - 273.15;
        }
    },
    FAHRENHEIT("°F", UnitType.TEMPERATURE) {
        @Override
        public double toBase(double value) {
            return (value - 32) * 5/9 + 273.15;
        }

        @Override
        public double fromBase(double value) {
            return (value - 273.15) * 9/5 + 32;
        }
    },

    SECONDS("sec", UnitType.TIME) {
        @Override
        public double toBase(double value) {
            return value;
        }

        @Override
        public double fromBase(double value) {
            return value;
        }
    },
    MINUTES("min", UnitType.TIME) {
        @Override
        public double toBase(double value) {
            return value * 60;
        }

        @Override
        public double fromBase(double value) {
            return value / 60;
        }
    },
    HOURS("h", UnitType.TIME) {
        @Override
        public double toBase(double value) {
            return value * 3600;
        }

        @Override
        public double fromBase(double value) {
            return value / 3600;
        }
    },
    DAYS("days", UnitType.TIME) {
        @Override
        public double toBase(double value) {
            return value * 86400;
        }

        @Override
        public double fromBase(double value) {
            return value / 86400;
        }
    };

    public enum UnitType {
        LENGTH("length"),
        MASS("mass"),
        TEMPERATURE("temperature"),
        TIME("time");

        private final String label;

        UnitType(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final String label;
    private final UnitType type;

    MeasurementUnit(String label, UnitType type) {
        this.label = label;
        this.type = type;
    }

    public abstract double toBase(double value);
    public abstract double fromBase(double value);

    public UnitType getType() {
        return type;
    }

    public static MeasurementUnit getDefault() {
        return METER;
    }

    @Override
    public String toString() {
        return label;
    }
}
