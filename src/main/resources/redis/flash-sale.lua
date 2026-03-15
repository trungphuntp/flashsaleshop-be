-- KEYS[1] = stock key
-- KEYS[2] = user buy key
-- ARGV[1] = quantity
-- ARGV[2] = max per user

if redis.call("EXISTS", KEYS[1]) == 0 then
    return -3 -- SẢN PHẨM KHÔNG TỒN TẠI
end

local stock = tonumber(redis.call("GET", KEYS[1]))
if not stock or stock < tonumber(ARGV[1]) then
    return -1 -- Hết hàng --
end

local bought = tonumber(redis.call("GET", KEYS[2]) or "0")
if bought +  tonumber(ARGV[1]) > tonumber(ARGV[2]) then
    return -2 -- Mua quá sản phẩm --
end

redis.call("DECRBY", KEYS[1], ARGV[1])
redis.call("INCRBY", KEYS[2], ARGV[1])

return 1