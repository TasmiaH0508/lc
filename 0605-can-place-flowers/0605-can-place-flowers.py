class Solution:
    def canPlaceFlowers(self, flowerbed: list[int], n: int) -> bool:
        flowers_added = 0
        for i in range(len(flowerbed)):
            start = max(0, i - 1)
            end = min(len(flowerbed), i + 2)
            can_place_flower = sum(flowerbed[start:end]) == 0

            if can_place_flower:
                flowerbed[i] = 1
                flowers_added += 1
        return flowers_added >= n