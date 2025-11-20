package enums;

import main.*;

public enum GENRE {
    DRAMA("obyczaj"){
        @Override
        public Program create(String title, int devices) {
            return new Drama(title, devices);
        }
    },
    COMEDY("komedia"){
        @Override
        public Program create(String title, int devices) {
            return new Comedy(title, devices);
        }
    },
    MUSICAL("muzyczny"){
        @Override
        public Program create(String title, int devices) {
            return new Musical(title, devices);
        }
    },
    ACTION("sensacja"){
        @Override
        public Program create(String title, int devices) {
            return new Action(title, devices);
        }
    };

    private final String name_polish;

    GENRE(String name_polish) {
        this.name_polish = name_polish;
    }

    @Override
    public String toString() {
        return this.name_polish;
    }

    public abstract Program create(String title, int devices);
}
