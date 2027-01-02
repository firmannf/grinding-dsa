package solution

func twoSum(nums []int, target int) []int {
    // OPTION 1: Brute force -> O(n^2)
    // Iterate through nums -> loop i -> O(n)
    // Iterate/check again one by one -> loop j -> O(n)
    // If nums[i] + nums[j] == target then return i, j
    // If not, return []
    // ans := make([]int, 2)
    // n := len(nums)
    // for i := 0; i < n; i++ {
    //     for j := i+1; j < n; j++ {
    //         if nums[i] + nums[j] == target {
    //             ans[0] = i
    //             ans[1] = j 
    //             break;
    //         }
    //     }
    // }
    // return ans

    // OPTION 2: HashMap -> O(n)
    // target = num1 + num2
    // num1 = target - num2
    // num2 = target - num1
    // Create hashmap to check if the number already seen or not
    // Iterate through nums -> loop i -> O(n)
    // Calculate -> num2 := target - num1
    // Check in hashmap maps[diff] -> O(1)
    // If found, then return i, diffIndex
    // If not found, then insert to hashmap -> maps[nums[i]] = the index
    n := len(nums)
    ans := make([]int, 2)
    maps := make(map[int]int)
    for i := 0; i < n; i++ {
        diff := target - nums[i]
        if idx, ok := maps[diff]; ok {
            ans[0] = i
            ans[1] = idx
            break;
        } else {
            maps[nums[i]] = i
        }
    }

    return ans
}
