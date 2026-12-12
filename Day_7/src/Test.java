import java.util.*;

public class Test {
    private static final Set<String> needed = new HashSet<>();
    private static final Set<String> points = new HashSet<>();
    private static final Map<String, Coordinates> results = new HashMap<>();

    public static void test() {

        //rec("X");
        findAllPoints();

        while (!results.containsKey("X")) {
            for (var curr : points) {
                if (results.containsKey(curr)) continue;
                List<String> possibleStrings = new ArrayList<>();
                for (var line : Main.listInput) {
                    if (((" ") + line + " ").contains(" " + curr + " ")) {
                        possibleStrings.add(line);
                    }
                }
                for (var line : possibleStrings) {
                    var point = line.substring(0, line.indexOf(' '));
                    var instructions = line.substring(line.indexOf(' ')).substring(4);

                    if (instructions.startsWith("at ")) {
                        var numbers = instructions.substring(3).split(",");
                        var x = Integer.parseInt(numbers[0]);
                        var y = Integer.parseInt(numbers[1]);

                        results.put(point, new Coordinates(x, y));
                    } else if (instructions.startsWith("between ")) {
                        var pointOne = instructions.substring(8, instructions.indexOf(' ', 8));
                        var pointTwo = instructions.substring(instructions.indexOf('d') + 2);

                        if (curr.equals(pointOne)) {
                            if (results.containsKey(pointTwo) && results.containsKey(point)) {
                                var diffX = results.get(point).getX() - results.get(pointTwo).getX();
                                var diffY = results.get(point).getY() - results.get(pointTwo).getY();

                                results.put(pointOne, new Coordinates(results.get(point).getX() + diffX, results.get(point).getY() + diffY));
                            } else {
                            }
                        } else if (curr.equals(pointTwo)) {
                            if (results.containsKey(pointOne) && results.containsKey(point)) {
                                var diffX = results.get(point).getX() - results.get(pointOne).getX();
                                var diffY = results.get(point).getY() - results.get(pointOne).getY();

                                results.put(pointTwo, new Coordinates(results.get(point).getX() + diffX, results.get(point).getY() + diffY));
                            } else {
                            }
                        } else {
                            if (results.containsKey(pointOne) && results.containsKey(pointTwo)) {
                                var difX = Math.abs(results.get(pointOne).getX() - results.get(pointTwo).getX()) / 2;
                                var difY = Math.abs(results.get(pointOne).getY() - results.get(pointTwo).getY()) / 2;

                                results.put(point, new Coordinates(results.get(pointOne).getX() > results.get(pointTwo).getX() ? results.get(pointOne).getX() - difX : results.get(pointTwo).getX() - difX, results.get(pointOne).getY() > results.get(pointTwo).getY() ? results.get(pointOne).getY() - difY : results.get(pointTwo).getY() - difY));
                            } else {
                            }
                        }
                    } else {
                        var split = instructions.split(" from ");
                        var pointOne = split[1];

                        if (curr.equals(pointOne)) {
                            if (results.containsKey(point)) {
                                var numbers = split[0].split(",");

                                var difX = Integer.parseInt(numbers[0]) * -1;
                                var difY = Integer.parseInt(numbers[1]) * -1;

                                results.put(pointOne, new Coordinates(results.get(point).getX() + difX, results.get(point).getY() + difY));
                            } else {
                            }

                        } else {
                            if (results.containsKey(pointOne)) {
                                var numbers = split[0].split(",");

                                results.put(point, new Coordinates(results.get(pointOne).getX() + Integer.parseInt(numbers[0]), results.get(pointOne).getY() + Integer.parseInt(numbers[1])));
                            } else {
                            }
                        }
                    }
                }
            }
        }
    }

    private static void rec(String curr) {
        if (needed.contains(curr)) {
            return;
        }
        needed.add(curr);
        List<String> possibleStrings = new ArrayList<>();
        for (var line : Main.listInput) {
            if (((" ") + line + " ").contains(" " + curr + " ")) {
                possibleStrings.add(line);
            }
        }
        for (var line : possibleStrings) {
            var point = line.substring(0, line.indexOf(' '));
            var instructions = line.substring(line.indexOf(' ')).substring(4);

            if (instructions.startsWith("at ")) {
                var numbers = instructions.substring(3).split(",");
                var x = Integer.parseInt(numbers[0]);
                var y = Integer.parseInt(numbers[1]);

                results.put(point, new Coordinates(x, y));
            } else if (instructions.startsWith("between ")) {
                var pointOne = instructions.substring(8, instructions.indexOf(' ', 8));
                var pointTwo = instructions.substring(instructions.indexOf('d') + 2);


                if (curr.equals(pointOne)) {
                    if (results.containsKey(pointTwo) && results.containsKey(point)) {
                        var diffX = results.get(point).getX() - results.get(pointTwo).getX();
                        var diffY = results.get(point).getY() - results.get(pointTwo).getY();

                        results.put(pointOne, new Coordinates(results.get(point).getX() + diffX, results.get(point).getY() + diffY));
                    } else {
                        rec(pointTwo);
                        rec(point);
                    }
                } else if (curr.equals(pointTwo)) {
                    if (results.containsKey(pointOne) && results.containsKey(point)) {
                        var diffX = results.get(point).getX() - results.get(pointOne).getX();
                        var diffY = results.get(point).getY() - results.get(pointOne).getY();

                        results.put(pointTwo, new Coordinates(results.get(point).getX() + diffX, results.get(point).getY() + diffY));
                    } else {
                        rec(pointOne);
                        rec(point);
                    }
                } else {
                    if (results.containsKey(pointOne) && results.containsKey(pointTwo)) {
                        var difX = Math.abs(results.get(pointOne).getX() - results.get(pointTwo).getX()) / 2;
                        var difY = Math.abs(results.get(pointOne).getY() - results.get(pointTwo).getY()) / 2;

                        results.put(point, new Coordinates(results.get(pointOne).getX() > results.get(pointTwo).getX() ? results.get(pointOne).getX() - difX : results.get(pointTwo).getX() - difX, results.get(pointOne).getY() > results.get(pointTwo).getY() ? results.get(pointOne).getY() - difY : results.get(pointTwo).getY() - difY));
                    } else {
                        rec(pointTwo);
                        rec(pointOne);
                    }
                }
            } else {
                var split = instructions.split(" from ");
                var pointOne = split[1];

                if (curr.equals(pointOne)) {
                    if (results.containsKey(point)) {
                        var numbers = split[0].split(",");

                        var difX = Integer.parseInt(numbers[0]) * -1;
                        var difY = Integer.parseInt(numbers[1]) * -1;

                        results.put(pointOne, new Coordinates(results.get(point).getX() + difX, results.get(point).getY() + difY));
                    } else {
                        rec(point);
                    }

                } else {
                    if (results.containsKey(pointOne)) {
                        var numbers = split[0].split(",");

                        results.put(point, new Coordinates(results.get(pointOne).getX() + Integer.parseInt(numbers[0]), results.get(pointOne).getY() + Integer.parseInt(numbers[1])));
                    } else {
                        rec(pointOne);
                    }
                }
            }
        }
    }

    private static void findAllPoints(){
        for(var line : Main.listInput){
                var point = line.substring(0, line.indexOf(' '));

                var instructions = line.substring(line.indexOf(' ')).substring(4);

                points.add(point);
                if (instructions.startsWith("between ")) {
                    var pointOne = instructions.substring(8, instructions.indexOf(' ', 8));
                    var pointTwo = instructions.substring(instructions.indexOf('d') + 2);


                    points.add(pointOne);
                    points.add(pointTwo);
                } else if(!instructions.startsWith("at")) {
                    var split = instructions.split(" from ");
                    var pointOne = split[1];

                    points.add(pointOne);
                }
        }
    }
}
