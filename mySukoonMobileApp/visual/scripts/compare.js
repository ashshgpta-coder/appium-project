const fs = require('fs');
const PNG = require('pngjs').PNG;
const pixelmatch = require('pixelmatch').default;
 
const baselinePath = process.argv[2];
const actualPath = process.argv[3];
const diffPath = process.argv[4];
 
const baseline = PNG.sync.read(
    fs.readFileSync(baselinePath)
);
 
const actual = PNG.sync.read(
    fs.readFileSync(actualPath)
);
 
if (
    baseline.width !== actual.width ||
    baseline.height !== actual.height
) {
    console.error(
        `Dimension mismatch:\nBaseline: ${baseline.width}x${baseline.height}\nActual: ${actual.width}x${actual.height}`
    );
 
    process.exit(1);
}
 
const diff = new PNG({
    width: baseline.width,
    height: baseline.height
});
 
const mismatchPixels = pixelmatch(
    baseline.data,
    actual.data,
    diff.data,
    baseline.width,
    baseline.height,
    {
        threshold: 0.1,
        includeAA: false,
        alpha: 0.1
    }
);
 
fs.writeFileSync(
    diffPath,
    PNG.sync.write(diff)
);
 
const mismatchPercentage =
    (
        mismatchPixels /
        (baseline.width * baseline.height)
    ) * 100;
 
console.log(
    mismatchPercentage.toFixed(4)
);