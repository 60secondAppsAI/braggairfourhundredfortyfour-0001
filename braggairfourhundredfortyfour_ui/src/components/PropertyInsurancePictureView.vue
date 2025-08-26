<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyInsurance-card" v-for="propertyInsurance in propertyInsurances" :key="propertyInsurance.propertyInsuranceId">
                <div class="propertyInsurance-info">
                
                         <div class="propertyInsurance-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyInsurance image" class="propertyInsurance-img" />
                        </div>

        		<div class="propertyInsurance-name"><a :href="'#propertyInsurance/' +  propertyInsurance.propertyInsuranceId"  target="_blank" class="propertyInsurance-link">{{ propertyInsurance.propertyId }}</a></div>
		  	        		<div class="propertyInsurance-detail">{{ propertyInsurance.insuranceProvider }}</div>
	        		<div class="propertyInsurance-detail">{{ propertyInsurance.policyNumber }}</div>
	        		<div class="propertyInsurance-detail">{{ propertyInsurance.coverageAmount }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        propertyInsurances: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.propertyInsurance-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyInsurance-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyInsurance-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyInsurance-info {
    margin-top: 0px;
}

.propertyInsurance-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyInsurance-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyInsurance-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyInsurance-image {
	height: 200px;

}

.propertyInsurance-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
