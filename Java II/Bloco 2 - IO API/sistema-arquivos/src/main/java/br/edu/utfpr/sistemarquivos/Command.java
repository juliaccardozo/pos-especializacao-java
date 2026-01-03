package br.edu.utfpr.sistemarquivos;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;

public enum Command {

    LIST() {
        @Override
        boolean accept(String command) {
            final var commands = command.split(" ");
            return commands.length > 0 && commands[0].startsWith("LIST") || commands[0].startsWith("list");
        }

        @Override
        Path execute(Path path) {

            System.out.println("Contents of " + path.toString());
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
                for (Path file: stream) {
                    System.out.println(file.getFileName());
                }
            } catch (IOException | DirectoryIteratorException x) {
                throw new UnsupportedOperationException("Not supported yet.");
            }

            return path;
        }
    },
    SHOW() {
        private String[] parameters = new String[]{};

        @Override
        void setParameters(String[] parameters) {
            this.parameters = parameters;
        }

        @Override
        boolean accept(String command) {
            final var commands = command.split(" ");
            return commands.length > 0 && commands[0].startsWith("SHOW") || commands[0].startsWith("show");
        }

        @Override
        Path execute(Path path) {
            if (parameters.length < 2) {
                throw new UnsupportedOperationException("Invalid command, must have parameters.");
            }

            Path pathParameter = path.resolve(parameters[1]);

            if (Files.isDirectory(pathParameter)) {
                throw new UnsupportedOperationException("This command should be used with files only.");
            }

            if (!parameters[1].endsWith(".txt")){
                throw new UnsupportedOperationException("Extension not supported.");
            }

            if (Files.notExists(pathParameter)) {
                throw new UnsupportedOperationException("File does not exists.");
            }

            try {
                FileReader fileReader = new FileReader();
                fileReader.read(pathParameter);
            } catch (IOException e) {
                throw new UnsupportedOperationException(e.getMessage());
            }

            return path;
        }
    },
    BACK() {
        @Override
        boolean accept(String command) {
            final var commands = command.split(" ");
            return commands.length > 0 && commands[0].startsWith("BACK") || commands[0].startsWith("back");
        }

        @Override
        Path execute(Path path) {

            if (path.endsWith("hd") || path.getParent() == null) {
                throw new UnsupportedOperationException("Can't leave root directory.");
            }

            return path.getParent();
        }
    },
    OPEN() {
        private String[] parameters = new String[]{};

        @Override
        void setParameters(String[] parameters) {
            this.parameters = parameters;
        }

        @Override
        boolean accept(String command) {
            final var commands = command.split(" ");
            return commands.length > 0 && commands[0].startsWith("OPEN") || commands[0].startsWith("open");
        }

        @Override
        Path execute(Path path) {
            if (parameters.length < 2) {
                throw new UnsupportedOperationException("Invalid command, must have parameters.");
            }

            Path pathParameter = path.resolve(parameters[1]);

            if (Files.notExists(pathParameter)) {
                throw new UnsupportedOperationException("File does not exists.");
            }

            if (!Files.isDirectory(pathParameter)) {
                throw new UnsupportedOperationException("Must be a directory.");
            }

            return pathParameter;
        }
    },
    DETAIL() {
        private String[] parameters = new String[]{};

        @Override
        void setParameters(String[] parameters) {
            this.parameters = parameters;
        }

        @Override
        boolean accept(String command) {
            final var commands = command.split(" ");
            return commands.length > 0 && commands[0].startsWith("DETAIL") || commands[0].startsWith("detail");
        }

        @Override
        Path execute(Path path) {
            if (parameters.length < 2) {
                throw new UnsupportedOperationException("Invalid command, must have parameters.");
            }

            Path pathParameter = path.resolve(parameters[1]);

            if (Files.notExists(pathParameter)) {
                throw new UnsupportedOperationException("File/Directory does not exists.");
            }

            BasicFileAttributeView fileAttributesView = Files.getFileAttributeView(pathParameter, BasicFileAttributeView.class);

            if (fileAttributesView == null) {
                throw new UnsupportedOperationException("Can't read file.");
            }

            try {
                BasicFileAttributes fileAttributes = fileAttributesView.readAttributes();

                System.out.println("Is directory [" + fileAttributes.isDirectory() + "]");
                System.out.println("Size [" + fileAttributes.size() + "]");
                System.out.println("Created on [" + fileAttributes.creationTime() + "]");
                System.out.println("Last access time [" + fileAttributes.lastAccessTime() + "]");
            } catch (IOException e) {
                throw new UnsupportedOperationException(e.getMessage());
            }

            return path;
        }
    },
    EXIT() {
        @Override
        boolean accept(String command) {
            final var commands = command.split(" ");
            return commands.length > 0 && commands[0].startsWith("EXIT") || commands[0].startsWith("exit");
        }

        @Override
        Path execute(Path path) {
            System.out.print("Saindo...");
            return path;
        }

        @Override
        boolean shouldStop() {
            return true;
        }
    };

    abstract Path execute(Path path) throws IOException;

    abstract boolean accept(String command);

    void setParameters(String[] parameters) {
    }

    boolean shouldStop() {
        return false;
    }

    public static Command parseCommand(String commandToParse) {

        if (commandToParse.isBlank()) {
            throw new UnsupportedOperationException("Type something...");
        }

        final var possibleCommands = values();

        for (Command possibleCommand : possibleCommands) {
            if (possibleCommand.accept(commandToParse)) {
                possibleCommand.setParameters(commandToParse.split(" "));
                return possibleCommand;
            }
        }

        throw new UnsupportedOperationException("Can't parse command [%s]".formatted(commandToParse));
    }
}
