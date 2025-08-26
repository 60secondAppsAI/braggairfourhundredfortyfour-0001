<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <propertyInsurance-table
            v-if="propertyInsurances && propertyInsurances.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:propertyInsurances="propertyInsurances"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-property-insurances="getAllPropertyInsurances"
             >

            </propertyInsurance-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PropertyInsuranceTable from "@/components/PropertyInsuranceTable";
import PropertyInsuranceService from "../services/PropertyInsuranceService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PropertyInsuranceTable,
  },
  data() {
    return {
      propertyInsurances: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllPropertyInsurances(sortBy='propertyInsuranceId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PropertyInsuranceService.getAllPropertyInsurances(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.propertyInsurances.length) {
					this.propertyInsurances = response.data.propertyInsurances;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching propertyInsurances:", error);
        }
        
      } catch (error) {
        console.error("Error fetching propertyInsurance details:", error);
      }
    },
  },
  mounted() {
    this.getAllPropertyInsurances();
  },
  created() {
    this.$root.$on('searchQueryForPropertyInsurancesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPropertyInsurances();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPropertyInsurances('propertyInsuranceId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
