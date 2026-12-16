class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> uncollidedAsteroids = new Stack<>();
        for (int asteroid : asteroids) {
            int currentAsteroidSize = Math.abs(asteroid);
            int collidingAsteroidSize = 0;
            while (this.canCollide(uncollidedAsteroids, asteroid)) {
                collidingAsteroidSize = uncollidedAsteroids.peek();

                if (collidingAsteroidSize <= currentAsteroidSize) {
                    uncollidedAsteroids.pop();
                }

                if (collidingAsteroidSize >= currentAsteroidSize) {
                    break;
                }
            }

            if (collidingAsteroidSize < currentAsteroidSize) {
                uncollidedAsteroids.push(asteroid);
            }
        }

        int[] res = new int[uncollidedAsteroids.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = uncollidedAsteroids.pop();
        }
        return res;
    }

    public boolean canCollide(Stack<Integer> s, int currentAsteroid) {
        if (s.empty()) {
            return false;
        }

        int mostRecent = s.peek();
        return mostRecent > 0 && currentAsteroid < 0;
    }
}